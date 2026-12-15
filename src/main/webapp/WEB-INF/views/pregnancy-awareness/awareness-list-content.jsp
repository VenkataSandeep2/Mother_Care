
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pregnancy Awareness | MotherCare</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/pregnancy-awareness.css">
</head>

<body>

<header class="header">
    <div class="logo">MotherCare</div>

    <nav>
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/pregnancy-awareness"
           class="active">Pregnancy Awareness</a>
        <a href="${pageContext.request.contextPath}/nutrition">Nutrition</a>
        <a href="${pageContext.request.contextPath}/profile">Profile</a>
    </nav>
</header>

<main>

    <!-- Hero Section -->
    <section class="hero">
        <div class="hero-content">
            <span class="tag">MotherCare Pregnancy Education</span>

            <h1>Your Pregnancy Journey,
                <span>Our Care and Guidance</span>
            </h1>

            <p>
                Explore pregnancy awareness, maternal wellness,
                nutrition guidance and educational information
                to support you throughout your pregnancy journey.
            </p>

            <a href="#categories" class="primary-btn">
                Explore Categories
            </a>
        </div>

        <div class="hero-image">
            <img src="${pageContext.request.contextPath}/images/pregnancy-hero.jpg"
                 alt="Pregnant woman representing maternal care">
        </div>
    </section>

    <!-- Explore Categories -->
    <section class="section" id="categories">
        <div class="section-heading">
            <h2>Explore Categories</h2>
            <p>Learn about important pregnancy-related topics.</p>
        </div>

        <div class="category-grid">

            <c:forEach var="category" items="${categories}">
                <article class="category-card">

                    <img src="${category.imageUrl}"
                         alt="${category.categoryName}">

                    <div class="card-content">
                        <h3>${category.categoryName}</h3>
                        <p>${category.description}</p>

                        <a href="${pageContext.request.contextPath}/pregnancy/category/${category.categorySlug}">
                            Learn More →
                        </a>
                    </div>

                </article>
            </c:forEach>

        </div>
    </section>

    <!-- Important Warning Signs -->
    <section class="warning-section">
        <div class="section-heading">
            <h2>Important Warning Signs</h2>
            <p>Know when to seek professional medical attention.</p>
        </div>

        <div class="warning-card">
            <h3>When should you seek medical help?</h3>

            <p>
                Severe abdominal pain, heavy vaginal bleeding,
                difficulty breathing, severe headache or other
                concerning symptoms require prompt medical assessment.
            </p>

            <p>
                Contact your healthcare provider or seek emergency
                care when symptoms are severe or urgent.
            </p>
        </div>
    </section>

    <!-- Featured Articles -->
    <section class="section">
        <div class="section-heading">
            <h2>Featured Articles</h2>
            <p>Explore selected pregnancy education articles.</p>
        </div>

        <div class="article-grid">

            <c:forEach var="article" items="${featuredArticles}">
                <article class="article-card">

                    <img src="${article.thumbnailUrl}"
                         alt="${article.title}">

                    <div class="card-content">
                        <h3>${article.title}</h3>

                        <p>${article.shortDescription}</p>

                        <a href="${pageContext.request.contextPath}/pregnancy/article/${article.slug}">
                            Read Article →
                        </a>
                    </div>

                </article>
            </c:forEach>

        </div>
    </section>

    <!-- Related Articles -->
    <section class="section">
        <div class="section-heading">
            <h2>Related Articles</h2>
            <p>Discover more useful maternal care information.</p>
        </div>

        <div class="related-grid">

            <c:forEach var="article" items="${relatedArticles}">
                <article class="related-card">
                    <h3>${article.title}</h3>
                    <p>${article.shortDescription}</p>

                    <a href="${pageContext.request.contextPath}/pregnancy/article/${article.slug}">
                        View Details →
                    </a>
                </article>
            </c:forEach>

        </div>
    </section>

</main>

<footer class="footer">
    <p>© 2026 MotherCare. Pregnancy Education and Maternal Wellness.</p>
</footer>

</body>
</html>
