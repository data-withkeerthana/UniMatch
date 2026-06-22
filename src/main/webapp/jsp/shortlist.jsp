<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.unimatch.model.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Shortlist - UniMatch</title>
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
            <li><a href="${pageContext.request.contextPath}/profile" class="nav-item">👤 My Profile</a></li>
            <li><a href="${pageContext.request.contextPath}/shortlist" class="nav-item active">⭐ Shortlist <span id="shortlist-count" class="badge badge-warning" style="margin-left:auto;">${shortlistCount}</span></a></li>
        </ul>
        <div class="sidebar-footer">
            <a href="${pageContext.request.contextPath}/logout" class="nav-item">🚪 Logout</a>
        </div>
    </aside>

    <!-- Main Content Area -->
    <main class="main-content">
        
        <header class="top-bar">
            <div>
                <h2 style="color: var(--text-main); margin: 0;">My Shortlist</h2>
                <p class="text-muted" style="margin: 0; font-size: 0.9rem;">Universities you've saved for later.</p>
            </div>
            <div class="user-info">
                <button onclick="window.print()" class="btn btn-secondary btn-sm">🖨️ Export / Print</button>
            </div>
        </header>

        <div class="content-wrapper">
            
            <c:if test="${empty shortlistedUniversities}">
                <div class="card w-100 text-center py-2">
                    <h3 class="mb-1">Your shortlist is empty!</h3>
                    <p class="text-muted mb-2">You haven't saved any universities yet. Go back to the dashboard to find your perfect matches.</p>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">Find Matches</a>
                </div>
            </c:if>

            <div class="uni-grid">
                <c:forEach var="uni" items="${shortlistedUniversities}">
                    <div class="card uni-card" id="shortlist-card-${uni.id}">
                        <div class="uni-header" style="margin-bottom: 0;">
                            <div class="uni-title">
                                <h3>${uni.name}</h3>
                                <div class="uni-location mb-1">
                                    ${uni.countryFlag} ${uni.city}, ${uni.country}
                                </div>
                            </div>
                        </div>

                        <div class="uni-details">
                            <div class="detail-row">
                                <span>World Ranking:</span>
                                <strong>#${uni.worldRanking}</strong>
                            </div>
                            <div class="detail-row">
                                <span>Tuition:</span>
                                <strong>$${uni.tuitionFee}/yr</strong>
                            </div>
                            
                            <div class="mt-1">
                                <label class="form-label" style="font-size: 0.8rem;">My Application Notes:</label>
                                <textarea id="notes-${uni.id}" class="form-control" rows="3" placeholder="Add deadlines, portal links, or thoughts here...">${uni.description}</textarea>
                            </div>
                        </div>

                        <div class="uni-actions" style="flex-wrap: wrap;">
                            <button class="btn btn-primary btn-sm btn-save-notes" style="flex: 1;" data-id="${uni.id}">Save Notes</button>
                            <button class="btn btn-danger btn-sm btn-remove" style="flex: 1;" data-id="${uni.id}">Remove</button>
                        </div>
                    </div>
                </c:forEach>
            </div>
            
        </div>
    </main>
</div>

<script>
    document.addEventListener('DOMContentLoaded', () => {
        // Save Notes
        document.querySelectorAll('.btn-save-notes').forEach(btn => {
            btn.addEventListener('click', function() {
                const uniId = this.getAttribute('data-id');
                const notes = document.getElementById(`notes-\${uniId}`).value;
                
                fetch('shortlist', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                    body: `action=updateNotes&universityId=\${uniId}&notes=\${encodeURIComponent(notes)}`
                })
                .then(res => res.json())
                .then(data => alert(data.message))
                .catch(err => console.error(err));
            });
        });

        // Remove from Shortlist
        document.querySelectorAll('.btn-remove').forEach(btn => {
            btn.addEventListener('click', function() {
                if(!confirm('Are you sure you want to remove this university from your shortlist?')) return;
                
                const uniId = this.getAttribute('data-id');
                
                fetch('shortlist', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                    body: `action=remove&universityId=\${uniId}`
                })
                .then(res => res.json())
                .then(data => {
                    if(data.success) {
                        // remove card from UI
                        const card = document.getElementById(`shortlist-card-\${uniId}`);
                        if(card) {
                            card.style.display = 'none';
                        }
                        // update count
                        const countBadge = document.getElementById('shortlist-count');
                        if(countBadge) {
                            let current = parseInt(countBadge.textContent);
                            if(current > 0) countBadge.textContent = current - 1;
                        }
                    } else {
                        alert(data.message);
                    }
                })
                .catch(err => console.error(err));
            });
        });
    });
</script>

</body>
</html>
