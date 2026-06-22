<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.unimatch.model.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile - UniMatch</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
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
            <li><a href="${pageContext.request.contextPath}/profile" class="nav-item active">👤 My Profile</a></li>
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
                <h2 style="color: var(--text-main); margin: 0;">My Profile</h2>
            </div>
        </header>

        <div class="content-wrapper">
            
            <div class="card" style="max-width: 800px; margin: 0 auto;">
                
                <c:if test="${not empty requestScope.error}">
                    <div class="alert alert-danger">${requestScope.error}</div>
                </c:if>
                
                <c:if test="${not empty requestScope.success}">
                    <div class="alert alert-success">${requestScope.success}</div>
                </c:if>

                <div class="progress-container">
                    <div class="d-flex justify-content-between">
                        <span class="font-weight-bold">Profile Completeness</span>
                        <span id="profile-progress-text" class="text-muted">Calculating...</span>
                    </div>
                    <div class="progress-bar">
                        <div id="profile-progress-bar" class="progress-fill" style="width: 0%;"></div>
                    </div>
                    <small class="text-muted">A complete profile ensures more accurate AI matching.</small>
                </div>

                <form action="${pageContext.request.contextPath}/profile" method="POST" id="profile-form" class="profile-form">
                    
                    <h3 class="mb-1" style="border-bottom: 1px solid var(--border-color); padding-bottom: 0.5rem;">Personal Information</h3>
                    <div class="profile-grid">
                        <div class="form-group">
                            <label class="form-label">Full Name</label>
                            <input type="text" class="form-control" value="${student.name}" readonly style="background-color: #f8f9fa;">
                        </div>
                        <div class="form-group">
                            <label class="form-label">Email Address</label>
                            <input type="email" class="form-control" value="${student.email}" readonly style="background-color: #f8f9fa;">
                        </div>
                    </div>

                    <h3 class="mt-2 mb-1" style="border-bottom: 1px solid var(--border-color); padding-bottom: 0.5rem;">Academic Profile</h3>
                    <div class="profile-grid">
                        <div class="form-group">
                            <label for="gpa" class="form-label">Current GPA (out of 4.0)</label>
                            <input type="number" step="0.01" min="0" max="4.0" id="gpa" name="gpa" class="form-control" value="${student.gpa == 0.0 ? '' : student.gpa}" placeholder="e.g. 3.5">
                        </div>
                        <div class="form-group">
                            <label for="greScore" class="form-label">GRE Score (Optional)</label>
                            <input type="number" min="260" max="340" id="greScore" name="greScore" class="form-control" value="${student.greScore == 0 ? '' : student.greScore}" placeholder="e.g. 320">
                        </div>
                        <div class="form-group">
                            <label for="gmatScore" class="form-label">GMAT Score (Optional)</label>
                            <input type="number" min="200" max="800" id="gmatScore" name="gmatScore" class="form-control" value="${student.gmatScore == 0 ? '' : student.gmatScore}" placeholder="e.g. 700">
                        </div>
                        <div class="form-group">
                            <label for="ieltsScore" class="form-label">IELTS Score (Optional)</label>
                            <input type="number" step="0.5" min="0" max="9" id="ieltsScore" name="ieltsScore" class="form-control" value="${student.ieltsScore == 0.0 ? '' : student.ieltsScore}" placeholder="e.g. 7.5">
                        </div>
                        <div class="form-group">
                            <label for="toeflScore" class="form-label">TOEFL Score (Optional)</label>
                            <input type="number" min="0" max="120" id="toeflScore" name="toeflScore" class="form-control" value="${student.toeflScore == 0 ? '' : student.toeflScore}" placeholder="e.g. 100">
                        </div>
                    </div>

                    <h3 class="mt-2 mb-1" style="border-bottom: 1px solid var(--border-color); padding-bottom: 0.5rem;">Preferences</h3>
                    <div class="profile-grid">
                        <div class="form-group">
                            <label for="budget" class="form-label">Annual Tuition Budget (USD)</label>
                            <input type="number" min="0" step="1000" id="budget" name="budget" class="form-control" value="${student.budget == 0 ? '' : student.budget}" placeholder="e.g. 40000">
                        </div>
                        <div class="form-group">
                            <label for="preferredCountry" class="form-label">Preferred Destination</label>
                            <select id="preferredCountry" name="preferredCountry" class="form-control">
                                <option value="">No Preference</option>
                                <c:forEach var="c" items="${countries}">
                                    <option value="${c}" ${student.preferredCountry == c ? 'selected' : ''}>${c}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="form-group">
                            <label for="preferredCourse" class="form-label">Preferred Field of Study</label>
                            <input type="text" id="preferredCourse" name="preferredCourse" class="form-control" value="${student.preferredCourse}" placeholder="e.g. Computer Science">
                        </div>
                        <div class="form-group">
                            <label for="workExperience" class="form-label">Work Experience (Months)</label>
                            <input type="number" min="0" id="workExperience" name="workExperience" class="form-control" value="${student.workExperience == 0 ? '' : student.workExperience}" placeholder="e.g. 24">
                        </div>
                    </div>

                    <div class="mt-2 text-right">
                        <button type="submit" class="btn btn-primary" style="padding: 0.8rem 2rem;">Save Profile & Re-Match</button>
                    </div>
                </form>
                
            </div>
            
        </div>
    </main>
</div>

<script src="${pageContext.request.contextPath}/js/profile.js"></script>

</body>
</html>
