
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>MotherCare - Home</title>

    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet">

    <link rel="stylesheet" href="/css/style.css">
</head>


<!-- Header -->
<body>
<!--
<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm">
    <div class="container">

        <a class="navbar-brand" href="/">
            MotherCare
        </a>

        <button class="navbar-toggler"
                type="button"
                data-bs-toggle="collapse"
                data-bs-target="#mainloginbar">

            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="mainNavbar">

            <ul class="navbar-nav ms-auto">

                <li class="nav-item">
                    <a class="nav-link" href="/">Home</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="#">Pregnancy</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="#">Baby Care</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="#">About Us</a>
                </li>

                <li class="nav-item">
                    <a class="btn btn-success ms-lg-3"
                       href="#">Login</a>
                </li>

            </ul>
        </div>
    </div>
</nav>
-->
<!-- SECTION 1: HERO -->

<section class="mc-hero">
    <div class="container">
        <div class="row align-items-center">

            <div class="col-lg-7">

                <span class="badge bg-success mb-3">
                    Welcome to MotherCare
                </span>

                <h1>
                    Your Journey.<br>
                    Our Care.
                </h1>

                <p class="lead">
                    Supporting you through pregnancy,
                    motherhood and baby care with
                    helpful educational resources
                    and personalized tracking.
                </p>

              <!--  <a href="/register"
                   class="btn btn-success btn-lg me-2">
                    Create an Account
                </a>-->

                <a href="#services"
                   class="btn btn-outline-success btn-lg">
                    Explore Services
                </a>
                <a href="${pageContext.request.contextPath}/register"
   class="btn btn-success btn-lg me-2">
    Create an Account
</a>

<a href="${pageContext.request.contextPath}/login"
   class="btn btn-outline-success btn-lg">
    Login
</a>

            </div>

            <div class="col-lg-5 mt-4 mt-lg-0">
                <div class="hero-image-placeholder">
                    <h3>Mother & Baby Care</h3>
                    <p>
                        A companion for every stage
                        of your journey.
                    </p>
                </div>
            </div>

        </div>
    </div>
</section>


<!-- SECTION 2: JOURNEY -->

<section class="container mc-section">

    <div class="text-center mb-4">

        <h2>Choose Your Journey</h2>

        <p>
            Explore resources based on your
            current stage of motherhood.
        </p>

    </div>

    <div class="row g-4">

        <div class="col-md-6 col-lg-3">
            <div class="card mc-card">
                <div class="card-body">
                    <h5>Pregnancy Planning</h5>
                    <p>
                        Explore educational information
                        for your planning journey.
                    </p>
                    <a href="/planning"
                       class="btn btn-outline-success">
                        Explore
                    </a>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-3">
            <div class="card mc-card">
                <div class="card-body">
                    <h5>Pregnancy Care</h5>
                    <p>
                        Explore pregnancy stages,
                        weekly information and guidance.
                    </p>
                    <a href="/pregnancy"
                       class="btn btn-outline-success">
                        Explore
                    </a>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-3">
            <div class="card mc-card">
                <div class="card-body">
                    <h5>Newborn Care</h5>
                    <p>
                        Explore newborn care and
                        early development information.
                    </p>
                    <a href="/newborn"
                       class="btn btn-outline-success">
                        Explore
                    </a>
                </div>
            </div>
        </div>

        <div class="col-md-6 col-lg-3">
            <div class="card mc-card">
                <div class="card-body">
                    <h5>Baby & Child Care</h5>
                    <p>
                        Explore baby growth,
                        milestones and activities.
                    </p>
                    <a href="/baby-care"
                       class="btn btn-outline-success">
                        Explore
                    </a>
                </div>
            </div>
        </div>

    </div>

</section>


<!-- SECTION 3: SERVICES -->

<section class="mc-services mc-section" id="services">

    <div class="container">

        <div class="text-center mb-4">
            <h2>Explore Our Services</h2>
            <p>
                Useful tools and educational resources
                in one place.
            </p>
        </div>

        <div class="row g-4">

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Pregnancy Tracking</h5>
                        <p>
                            Explore pregnancy weeks,
                            trimesters and milestones.
                        </p>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Mother Health</h5>
                        <p>
                            Maintain personal health
                            records and measurements.
                        </p>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Nutrition & Meal Plans</h5>
                        <p>
                            Explore educational nutrition
                            information and recipes.
                        </p>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Baby Growth</h5>
                        <p>
                            Maintain baby growth
                            and measurement records.
                        </p>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Vaccination Tracker</h5>
                        <p>
                            Organize vaccination
                            schedules and records.
                        </p>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card mc-card">
                    <div class="card-body">
                        <h5>Baby Products</h5>
                        <p>
                            Discover age-group-based
                            products and recommendations.
                        </p>
                    </div>
                </div>
            </div>

        </div>

    </div>

</section>


<!-- SECTION 4: WHY MOTHERCARE -->

<section class="container mc-section">

    <div class="text-center">

        <h2>Why MotherCare?</h2>

        <p>
            An organized platform for pregnancy
            and early childhood information.
        </p>

    </div>

    <div class="row g-4 mt-3">

        <div class="col-md-4 text-center">
            <h5>Organized Information</h5>
            <p>
                Access information according
                to your journey stage.
            </p>
        </div>

        <div class="col-md-4 text-center">
            <h5>Personalized Tracking</h5>
            <p>
                Maintain your pregnancy
                and baby records.
            </p>
        </div>

        <div class="col-md-4 text-center">
            <h5>Multiple Languages</h5>
            <p>
                Planned support for English,
                Telugu and Hindi.
            </p>
        </div>

    </div>

</section>


<!-- SECTION 5: HOW IT WORKS -->

<section class="mc-services mc-section">

    <div class="container text-center">

        <h2>How MotherCare Works</h2>

        <div class="row g-4 mt-3">

            <div class="col-md-3">
                <h5>01. Register</h5>
                <p>Create your account.</p>
            </div>

            <div class="col-md-3">
                <h5>02. Select Journey</h5>
                <p>Choose your current stage.</p>
            </div>

            <div class="col-md-3">
                <h5>03. Complete Profile</h5>
                <p>Enter the required details.</p>
            </div>

            <div class="col-md-3">
                <h5>04. Explore</h5>
                <p>Access your personalized dashboard.</p>
            </div>

        </div>

    </div>

</section>


<!-- SECTION 6: FAQ -->

<section class="container mc-section">

    <h2 class="text-center mb-4">
        Frequently Asked Questions
    </h2>

    <div class="accordion" id="motherCareFaq">

        <div class="accordion-item">
            <h2 class="accordion-header">
                <button class="accordion-button"
                        type="button"
                        data-bs-toggle="collapse"
                        data-bs-target="#faqOne">
                    What is MotherCare?
                </button>
            </h2>

            <div id="faqOne"
                 class="accordion-collapse collapse show"
                 data-bs-parent="#motherCareFaq">

                <div class="accordion-body">
                    MotherCare is a web application
                    for pregnancy, motherhood and
                    baby-care information and tracking.
                </div>

            </div>
        </div>

        <div class="accordion-item">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed"
                        type="button"
                        data-bs-toggle="collapse"
                        data-bs-target="#faqTwo">
                    Can I maintain baby records?
                </button>
            </h2>

            <div id="faqTwo"
                 class="accordion-collapse collapse"
                 data-bs-parent="#motherCareFaq">

                <div class="accordion-body">
                    Registered users will be able
                    to maintain multiple baby profiles
                    and related records.
                </div>

            </div>
        </div>

        <div class="accordion-item">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed"
                        type="button"
                        data-bs-toggle="collapse"
                        data-bs-target="#faqThree">
                    Does MotherCare provide medical treatment?
                </button>
            </h2>

            <div id="faqThree"
                 class="accordion-collapse collapse"
                 data-bs-parent="#motherCareFaq">

                <div class="accordion-body">
                    No. MotherCare provides educational
                    information and tracking tools.
                    It does not replace professional
                    medical advice or treatment.
                </div>

            </div>
        </div>

    </div>

</section>


<!-- SECTION 7: CALL TO ACTION -->

<section class="mc-cta text-center">

    <div class="container">

        <h2>Start Your MotherCare Journey</h2>

        <p>
            Create your account and explore
            the features of MotherCare.
        </p>

        <a href="/register"
           class="btn btn-light btn-lg">
            Register Now
        </a>

    </div>

</section>

<!-- Footer -->


<script
  src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js">
</script>

<script src="/js/app.js"></script>

</body>
</html>
