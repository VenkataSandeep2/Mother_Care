<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<aside class="mc-sidebar">

    <div class="mc-sidebar-header">

        <div class="mc-brand">

            <div class="mc-brand-icon">
                MC
            </div>

            <div>
                <h5>MotherCare</h5>
                <small>Mother &amp; Baby Care</small>
            </div>

        </div>

        <button type="button"
                class="mc-sidebar-toggle"
                data-bs-toggle="collapse"
                data-bs-target="#mcSidebarContent"
                aria-controls="mcSidebarContent"
                aria-expanded="true"
                aria-label="Toggle navigation">

            <span class="mc-toggle-lines"></span>

        </button>

    </div>

    <div class="collapse show mc-sidebar-content"
         id="mcSidebarContent">

        <div class="mc-menu-heading">
            MAIN MENU
        </div>

      
<ul class="mc-sidebar-menu">

    <c:choose>

        <%-- ADMIN NAVIGATION --%>

		<c:when test="${pageContext.request.isUserInRole('ADMIN')}">

            <li class="${activeMenu == 'admin' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/admin/dashboard">
                    <span>Admin Dashboard</span>
                </a>
            </li>

            <li class="${activeMenu == 'admin-products' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/admin/products">
                    <span>Manage Food Products</span>
                </a>
            </li>

            <li class="${activeMenu == 'admin-food-plan' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/admin/food-plans">
                    <span>Pregnancy Food Planner</span>
                </a>
            </li>

            <li class="${activeMenu == 'about-us' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/about">
                    <span>About Us</span>
                </a>
            </li>

        </c:when>

        <%-- CUSTOMER NAVIGATION --%>

        <c:otherwise>

            <li class="${activeMenu == 'dashboard' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/dashboard">
                    <span>Dashboard</span>
                </a>
            </li>

            <li class="${activeMenu == 'pregnancy' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/pregnancy-care">
                    <span>Pregnancy Care</span>
                </a>
            </li>

            <li class="${activeMenu == 'nutrition' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/nutrition">
                    <span>Nutrition</span>
                </a>
            </li>

            <li class="${activeMenu == 'pregnancy-profile' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/pregnancy-profile">
                    <span>Pregnancy Profile</span>
                </a>
            </li>
            
             <li class="${activeMenu == 'physical-activity' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/physical-activity">
                    <span>physical Activity</span>
                </a>
            </li>

            <li class="${activeMenu == 'about-us' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/about">
                    <span>About Us</span>
                </a>
            </li>

            <li class="${activeMenu == 'profile' ? 'active' : ''}">
                <a href="${pageContext.request.contextPath}/profile">
                    <span>Profile Update</span>
                </a>
            </li>

        </c:otherwise>

    </c:choose>

</ul>

        <div class="mc-sidebar-note">

            <strong>Your journey matters.</strong>

            <p>
                Supporting you through pregnancy
                and motherhood.
            </p>

        </div>

    </div>

</aside>
