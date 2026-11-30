
<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="mc-dashboard-layout">

    <%@ include file="dashboard-sidebar.jsp" %>

    <main class="mc-dashboard-main">

        <div class="mc-dashboard-header">

            <div>
                <h2>Dashboard</h2>	

                <p>
                    Welcome,
                    <strong>
                    
                    <c:out value="${userName}"/></strong>.
                    Your MotherCare journey starts here.
                </p>
            </div>

        </div>

        <section class="mc-welcome-card">

            <div>

                <span class="mc-welcome-label">
                    YOUR JOURNEY, YOUR CARE
                </span>

                <h2>
                    Welcome to MotherCare,
                    <c:out value="${userName}"/>!
                </h2>

                <p>
                    Your journey, your care and your wellbeing.
                    We are here to support you at every stage.
                </p>

                <div class="mt-3">

                    <span class="badge bg-success">
                        <c:choose>

                            <c:when test="${journeyType == 'PLANNING'}">
                                Planning a Baby
                            </c:when>

                            <c:when test="${journeyType == 'PREGNANCY'}">
                                Pregnancy Care
                            </c:when>

                            <c:when test="${journeyType == 'BABY_CARE'}">
                                Baby Care
                            </c:when>

                            <c:when test="${journeyType == 'AWARENESS'}">
                                Awareness
                            </c:when>

                            <c:otherwise>
                                General Journey
                            </c:otherwise>

                        </c:choose>
                    </span>

                </div>

            </div>

        </section>

        <section class="mc-dashboard-placeholder">

            <div class="mc-placeholder-icon">♡</div>

            <h4>Your MotherCare Dashboard</h4>

            <p>
                Your personalized information and selected
                journey details will appear here.
            </p>

        </section>

    </main>

</div>
