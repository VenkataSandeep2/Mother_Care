
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm">
    <div class="container-fluid px-4">

        <a class="navbar-brand" href="#">
            MotherCare
        </a>

        <div class="ms-auto">

            <c:if test="${not empty pageContext.request.userPrincipal}">

                <form action="${pageContext.request.contextPath}/logout"
                      method="post"
                      class="d-inline">

                    <input type="hidden"
                           name="${_csrf.parameterName}"
                           value="${_csrf.token}"/>

                    <button type="submit"
                            class="btn btn-success px-4">
                        Logout
                    </button>

                </form>

            </c:if>

        </div>

    </div>
</nav>
