<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>UniMatch - AI-Powered University Shortlisting</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="landing-body">

    <!-- Navbar -->
    <nav class="navbar">
        <div class="navbar-brand">
            🎓 UniMatch
        </div>
        <div class="navbar-nav">
            <a href="${pageContext.request.contextPath}/login" class="btn btn-secondary" style="margin-right: 10px;">Login</a>
            <a href="${pageContext.request.contextPath}/register" class="btn btn-primary">Sign Up</a>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero-section">
        <h1>Find Your Perfect University Match</h1>
        <p>Our advanced AI algorithm analyzes your profile to recommend the best universities for your goals. Stop guessing, start applying with confidence.</p>
        <div class="mt-2">
            <a href="${pageContext.request.contextPath}/register" class="btn btn-primary" style="font-size: 1.2rem; padding: 1rem 2rem;">Get Started Free</a>
        </div>
    </section>

    <!-- Features Section -->
    <section class="features-section">
        <h2 class="text-center" style="font-size: 2.5rem; margin-bottom: 1rem;">Why Use UniMatch?</h2>
        <p class="text-center text-muted">Built for students who want data-driven decisions.</p>
        
        <div class="features-grid">
            <div class="feature-card">
                <div class="feature-icon">🧠</div>
                <h3>AI-Powered Matching</h3>
                <p>We use advanced weighted algorithms and cosine similarity to find your perfect fit based on GPA, scores, and budget.</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">📊</div>
                <h3>Smart Comparison</h3>
                <p>Compare multiple universities side-by-side. View clear metrics on tuition, acceptance rates, and requirements.</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">📁</div>
                <h3>Shortlist Management</h3>
                <p>Save your favorite universities, add personal notes, and keep track of your application targets in one place.</p>
            </div>
        </div>
    </section>

    <!-- Stats Section -->
    <section style="background-color: var(--secondary); color: white; padding: 4rem 5%; text-align: center;">
        <div class="d-flex justify-content-center gap-1" style="flex-wrap: wrap; gap: 4rem;">
            <div>
                <h2 style="font-size: 3rem; color: var(--primary-light); margin: 0;">50+</h2>
                <p style="text-transform: uppercase; letter-spacing: 1px;">Top Universities</p>
            </div>
            <div>
                <h2 style="font-size: 3rem; color: var(--success); margin: 0;">8</h2>
                <p style="text-transform: uppercase; letter-spacing: 1px;">Countries Supported</p>
            </div>
            <div>
                <h2 style="font-size: 3rem; color: var(--warning); margin: 0;">100%</h2>
                <p style="text-transform: uppercase; letter-spacing: 1px;">Free to Use</p>
            </div>
        </div>
    </section>

    <footer style="text-align: center; padding: 2rem; background-color: var(--bg-card); border-top: 1px solid var(--border-color);">
        <p class="text-muted">© 2026 UniMatch. Built for Ambitio Technologies Interview.</p>
    </footer>

</body>
</html>
