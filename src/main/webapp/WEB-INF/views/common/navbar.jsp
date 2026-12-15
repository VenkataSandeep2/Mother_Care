
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<nav class="navbar navbar-expand-lg mc-navbar">

    <div class="container-fluid px-4">

        <%-- BRAND --%>
        <a class="navbar-brand mc-navbar-brand"
           href="${pageContext.request.contextPath}/dashboard">

            <span class="mc-navbar-logo">MC</span>
            MotherCare

        </a>

        <%-- RIGHT SIDE --%>
        <div class="ms-auto d-flex align-items-center gap-3">

            <c:if test="${not empty pageContext.request.userPrincipal}">

                <span class="mc-user-label">
                    Welcome,
                    <c:out value="${pageContext.request.userPrincipal.name}"/>
                </span>
                

                <%-- SPRING SECURITY LOGOUT --%>
                <form action="${pageContext.request.contextPath}/logout"
                      method="post"
                      class="m-0">

                    <input type="hidden"
                           name="${_csrf.parameterName}"
                           value="${_csrf.token}"/>


                    <button type="submit"
                            class="mc-logout-button">
                            <style>
</style>
                        Logout
                    </button>

                </form>

            </c:if>

        </div>

    </div>

</nav>
