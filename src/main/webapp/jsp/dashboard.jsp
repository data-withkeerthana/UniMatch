<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.unimatch.model.*, java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<%
    Student student = (Student) session.getAttribute("student");
    if (student == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - UniMatch</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>

<div class="app-container">
    
    <!-- Sidebar Navigation -->
    <aside class="sidebar">
        <div class="sidebar-header">
            <h2>🎓 UniMatch</h2>
        </div>
        <ul class="sidebar-nav">
            <li><a href="${pageContext.request.contextPath}/dashboard" class="nav-item active">📊 Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/profile" class="nav-item">👤 My Profile</a></li>
            <li>
                <a href="${pageContext.request.contextPath}/shortlist" class="nav-item">
                    ⭐ Shortlist 
                    <span id="shortlist-count" class="badge badge-warning" style="margin-left:auto;">${shortlistCount}</span>
                </a>
            </li>
            <li><a href="#" class="nav-item text-muted">💬 AI Counselor (Coming Soon)</a></li>
        </ul>
        <div class="sidebar-footer">
            <a href="${pageContext.request.contextPath}/logout" class="nav-item">🚪 Logout</a>
        </div>
    </aside>

    <!-- Main Content Area -->
    <main class="main-content">
        
        <!-- Top Header Bar -->
        <header class="top-bar">
            <div>
                <h2 style="color: var(--text-main); margin: 0;">Welcome, ${student.name}! 👋</h2>
                <p class="text-muted" style="margin: 0; font-size: 0.9rem;">Here are your AI-powered university recommendations.</p>
            </div>
            <div class="user-info">
                <a href="${pageContext.request.contextPath}/profile" class="btn btn-secondary btn-sm">Edit Profile</a>
                <div class="user-avatar">${student.name.substring(0,1).toUpperCase()}</div>
            </div>
        </header>

        <div class="content-wrapper">
            
            <!-- Quick Stats Row -->
            <div class="stats-grid">
                <div class="card stat-card">
                    <p>Top Match Score</p>
                    <h3><fmt:formatNumber value="${topScore}" pattern="#.#"/>%</h3>
                </div>
                <div class="card stat-card" style="border-left-color: var(--success);">
                    <p>Universities Matched</p>
                    <h3 style="color: var(--success);">${totalUniversities}</h3>
                </div>
                <div class="card stat-card" style="border-left-color: var(--warning);">
                    <p>Shortlisted</p>
                    <h3 style="color: var(--warning);">${shortlistCount}</h3>
                </div>
            </div>

            <!-- Filter and Search Bar -->
            <div class="filter-bar">
                <form action="${pageContext.request.contextPath}/dashboard" method="GET" id="filter-form" style="display: flex; gap: 1rem; flex-wrap: wrap; width: 100%; align-items: center;">
                    
                    <div class="filter-group">
                        <label for="country">Country:</label>
                        <select name="country" id="country" class="filter-select" onchange="this.form.submit()">
                            <option value="all">All Countries</option>
                            <c:forEach var="c" items="${countries}">
                                <option value="${c}" ${selectedCountry == c ? 'selected' : ''}>${c}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="filter-group">
                        <label for="sortBy">Sort By:</label>
                        <select name="sortBy" id="sortBy" class="filter-select" onchange="this.form.submit()">
                            <option value="score" ${selectedSort == 'score' ? 'selected' : ''}>Match Score (High-Low)</option>
                            <option value="ranking" ${selectedSort == 'ranking' ? 'selected' : ''}>World Ranking</option>
                            <option value="tuition" ${selectedSort == 'tuition' ? 'selected' : ''}>Tuition Fee (Low-High)</option>
                            <option value="acceptance" ${selectedSort == 'acceptance' ? 'selected' : ''}>Acceptance Rate</option>
                        </select>
                    </div>

                    <div class="search-box">
                        <span class="search-icon">🔍</span>
                        <input type="text" id="search-input" placeholder="Search for a university...">
                        <div id="search-results" style="display: none;"></div>
                    </div>
                    
                    <button type="button" id="compare-btn" class="btn btn-primary" style="display:none; margin-left: auto;">Compare (0)</button>
                </form>
            </div>

            <!-- Results Grid -->
            <div class="uni-grid">
                <c:if test="${empty matchResults}">
                    <div class="card w-100 text-center py-2" style="grid-column: 1 / -1;">
                        <h3>No universities found matching your criteria.</h3>
                        <p>Try adjusting your filters or search query.</p>
                        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary mt-1">Clear Filters</a>
                    </div>
                </c:if>

                <c:forEach var="result" items="${matchResults}">
                    <div class="card uni-card">
                        <div class="uni-header">
                            <div class="uni-title">
                                <h3>
                                    <input type="checkbox" class="compare-checkbox" value="${result.university.id}" title="Select for comparison">
                                    ${result.university.name}
                                </h3>
                                <div class="uni-location">
                                    ${result.university.countryFlag} ${result.university.city}, ${result.university.country}
                                    <span class="badge badge-primary ml-1">Rank #${result.university.worldRanking}</span>
                                </div>
                            </div>
                            
                            <!-- Determine Score Color -->
                            <c:set var="scoreClass" value="score-average"/>
                            <c:if test="${result.overallScore >= 80}"><c:set var="scoreClass" value="score-excellent"/></c:if>
                            <c:if test="${result.overallScore >= 60 && result.overallScore < 80}"><c:set var="scoreClass" value="score-good"/></c:if>
                            <c:if test="${result.overallScore < 40}"><c:set var="scoreClass" value="score-poor"/></c:if>
                            
                            <div class="match-score ${scoreClass}" title="Overall Match Score">
                                <fmt:formatNumber value="${result.overallScore}" pattern="#.#"/>%
                            </div>
                        </div>

                        <div class="uni-details">
                            <div class="detail-row">
                                <span>Tuition:</span>
                                <strong>$${result.university.tuitionFee}/yr</strong>
                            </div>
                            <div class="detail-row">
                                <span>GPA Required:</span>
                                <strong>${result.university.gpaRequirement}/4.0</strong>
                            </div>
                            <div class="detail-row">
                                <span>Acceptance Rate:</span>
                                <strong>${result.university.acceptanceRate}%</strong>
                            </div>
                            
                            <div style="margin-top: 1rem;">
                                <!-- Small visual representation of score breakdown -->
                                <div style="display: flex; height: 6px; border-radius: 3px; overflow: hidden; background: #e9ecef; margin-bottom: 5px;">
                                    <div style="width: ${result.gpaScore}%; background: var(--primary);" title="GPA Match"></div>
                                </div>
                                <div style="display: flex; justify-content: space-between; font-size: 0.7rem; color: var(--text-muted);">
                                    <span>GPA Fit: <fmt:formatNumber value="${result.gpaScore}" pattern="#"/>%</span>
                                    <span>Budget Fit: <fmt:formatNumber value="${result.budgetScore}" pattern="#"/>%</span>
                                </div>
                            </div>
                        </div>

                        <div class="uni-actions">
                            <button class="btn btn-secondary btn-sm btn-shortlist w-100" data-id="${result.university.id}">⭐ Shortlist</button>
                            <a href="${pageContext.request.contextPath}/compare?ids=${result.university.id}" class="btn btn-primary btn-sm w-100">View Details</a>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
        </div>
    </main>
</div>

<script src="${pageContext.request.contextPath}/js/dashboard.js"></script>
<script src="${pageContext.request.contextPath}/js/search.js"></script>

</body>
</html>
