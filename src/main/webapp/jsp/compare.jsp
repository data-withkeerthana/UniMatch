<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.unimatch.model.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Compare Universities - UniMatch</title>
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
            <li><a href="${pageContext.request.contextPath}/dashboard" class="nav-item">📊 Dashboard</a></li>
            <li><a href="${pageContext.request.contextPath}/profile" class="nav-item">👤 My Profile</a></li>
            <li><a href="${pageContext.request.contextPath}/shortlist" class="nav-item">⭐ Shortlist</a></li>
        </ul>
        <div class="sidebar-footer">
            <a href="${pageContext.request.contextPath}/logout" class="nav-item">🚪 Logout</a>
        </div>
    </aside>

    <!-- Main Content Area -->
    <main class="main-content">
        
        <header class="top-bar">
            <div>
                <h2 style="color: var(--text-main); margin: 0;">Compare Universities</h2>
                <p class="text-muted" style="margin: 0; font-size: 0.9rem;">Side-by-side comparison of your selected universities.</p>
            </div>
            <div class="user-info">
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary btn-sm">← Back to Dashboard</a>
            </div>
        </header>

        <div class="content-wrapper">
            
            <c:if test="${empty universities}">
                <div class="card w-100 text-center py-2">
                    <h3 class="mb-1">No universities selected for comparison.</h3>
                    <p class="text-muted mb-2">Go back to the dashboard and select up to 3 universities to compare.</p>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">Go to Dashboard</a>
                </div>
            </c:if>

            <c:if test="${not empty universities}">
                
                <div class="card mb-2">
                    <div class="compare-container">
                        <table class="compare-table">
                            <thead>
                                <tr>
                                    <th>Criteria</th>
                                    <c:forEach var="uni" items="${universities}">
                                        <th style="background-color: var(--primary); font-size: 1.1rem; text-align: center;">${uni.name}</th>
                                    </c:forEach>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td><strong>Match Score</strong></td>
                                    <c:forEach var="res" items="${matchResults}">
                                        <td class="text-center highlight-best" style="font-size: 1.2rem;">
                                            <fmt:formatNumber value="${res.overallScore}" pattern="#.#"/>%
                                        </td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>Location</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">${uni.countryFlag} ${uni.city}, ${uni.country}</td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>World Ranking</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">#${uni.worldRanking}</td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>GPA Requirement</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">${uni.gpaRequirement}/4.0</td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>Tuition Fee</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">$${uni.tuitionFee}/yr</td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>Acceptance Rate</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">${uni.acceptanceRate}%</td>
                                    </c:forEach>
                                </tr>
                                <tr>
                                    <td><strong>Scholarships</strong></td>
                                    <c:forEach var="uni" items="${universities}">
                                        <td class="text-center">${uni.scholarshipAvailable ? '✅ Yes' : '❌ No'}</td>
                                    </c:forEach>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- Visual Comparison Chart -->
                <div class="card">
                    <h3 class="mb-1">Score Breakdown Comparison</h3>
                    <div style="height: 400px; width: 100%;">
                        <canvas id="compareChart"></canvas>
                    </div>
                </div>

            </c:if>
            
        </div>
    </main>
</div>

<c:if test="${not empty universities}">
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const ctx = document.getElementById('compareChart').getContext('2d');
        
        // Prepare data from JSP tags
        const labels = ['Overall Match', 'GPA Fit', 'Test Scores Fit', 'Budget Fit'];
        const datasets = [];
        
        const colors = [
            { bg: 'rgba(67, 97, 238, 0.5)', border: 'rgb(67, 97, 238)' },
            { bg: 'rgba(6, 214, 160, 0.5)', border: 'rgb(6, 214, 160)' },
            { bg: 'rgba(255, 209, 102, 0.5)', border: 'rgb(255, 209, 102)' }
        ];

        <c:forEach var="res" items="${matchResults}" varStatus="status">
            datasets.push({
                label: '${res.university.name}',
                data: [
                    ${res.overallScore}, 
                    ${res.gpaScore}, 
                    ${res.testScore}, 
                    ${res.budgetScore}
                ],
                backgroundColor: colors[${status.index} % colors.length].bg,
                borderColor: colors[${status.index} % colors.length].border,
                borderWidth: 1
            });
        </c:forEach>

        new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: datasets
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true,
                        max: 100,
                        title: {
                            display: true,
                            text: 'Score (%)'
                        }
                    }
                }
            }
        });
    });
</script>
</c:if>

</body>
</html>
