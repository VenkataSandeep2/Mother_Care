
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<%@ include file="navbar.jsp" %>

<c:choose>

    <%-- Authenticated pages --%>
    <c:when test="${not empty activeMenu}">

        <div class="mc-app-layout">

            <jsp:include
                page="/WEB-INF/views/dashboard/dashboard-sidebar.jsp" />

            <main class="mc-main-content">

                <jsp:include page="${contentPage}" flush="true" />

            </main>

        </div>

    </c:when>

    <%-- Public pages: Welcome, Login and Register --%>
    <c:otherwise>

        <jsp:include page="${contentPage}" flush="true" />

    </c:otherwise>

</c:choose>

<%@ include file="footer.jsp" %>
