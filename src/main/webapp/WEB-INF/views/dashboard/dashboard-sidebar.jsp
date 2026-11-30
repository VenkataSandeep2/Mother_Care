
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<aside class="mc-sidebar">

    <div class="mc-sidebar-heading">
        <h5>MotherCare</h5>
        <small>MAIN MENU</small>
    </div>

    <ul class="mc-sidebar-menu">

        <!-- Common menu -->
        <li class="${activeMenu == 'dashboard' ? 'active' : ''}">
            <a href="${pageContext.request.contextPath}/dashboard">
                <span>Dashboard</span>
            </a>
        </li>

        <li>
            <a href="#">
                <span>Our Services</span>
            </a>
        </li>

        <!-- Planning a Baby -->
        <c:if test="${journeyType == 'PLANNING'}">

            <li><a href="#"><span>Pregnancy Planning</span></a></li>
            <li><a href="#"><span>Pre-Pregnancy Health</span></a></li>
            <li><a href="#"><span>Nutrition & Lifestyle</span></a></li>
            <li><a href="#"><span>Planning Checklist</span></a></li>

        </c:if>

        <!-- Pregnancy Care -->
        <c:if test="${journeyType == 'PREGNANCY'}">

            <li><a href="#"><span>Weekly Pregnancy Tracking</span></a></li>
            <li><a href="#"><span>Mother Health Tracking</span></a></li>
            <li><a href="#"><span>Pregnancy Nutrition</span></a></li>
            <li><a href="#"><span>Exercise & Yoga</span></a></li>
            <li><a href="#"><span>Tests & Checkups</span></a></li>

        </c:if>

        <!-- Baby Care -->
        <c:if test="${journeyType == 'BABY_CARE'}">

            <li><a href="#"><span>Baby Profile</span></a></li>
            <li><a href="#"><span>Baby Growth Tracking</span></a></li>
            <li><a href="#"><span>Baby Nutrition & Feeding</span></a></li>
            <li><a href="#"><span>Weekly & Monthly Milestones</span></a></li>
            <li><a href="#"><span>Vaccination Tracking</span></a></li>
            <li><a href="#"><span>Baby Products</span></a></li>

        </c:if>

        <!-- Awareness -->
        <c:if test="${journeyType == 'AWARENESS'}">

            <li><a href="#"><span>Pregnancy Awareness</span></a></li>
            <li><a href="#"><span>Mother Care Education</span></a></li>
            <li><a href="#"><span>Baby Care Education</span></a></li>
            <li><a href="#"><span>Nutrition Articles</span></a></li>

        </c:if>

        <!-- Common additional options -->
        <li>
            <a href="#">
                <span>Notifications</span>
            </a>
        </li>

        <li>
            <a href="#">
                <span>About Us</span>
            </a>
        </li>

        <li>
            <a href="${pageContext.request.contextPath}/pregnancy-profile"
			   class="mc-sidebar-menu">
    		<i class="bi bi-person-heart"></i>
    		<span>Pregnancy Profile</span>
		</a>
        </li>

    </ul>

</aside>
