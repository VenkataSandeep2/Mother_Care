<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="mc-activity-page">

<style>

.mc-activity-page {
    padding: 24px;
    background: #f5f8fc;
    color: #263b53;
}

.mc-activity-page * {
    box-sizing: border-box;
}

.mc-activity-header {
    padding: 28px;
    border-radius: 18px;
    background: linear-gradient(120deg, #e7f2ff, #f3edff);
    margin-bottom: 24px;
}

.mc-activity-header h2 {
    color: #174f89;
    font-size: 26px;
    font-weight: 700;
}

.mc-activity-header p {
    color: #64788e;
    margin-bottom: 0;
}

.mc-activity-section {
    margin-bottom: 25px;
}

.mc-activity-heading {
    color: #174f89;
    font-size: 20px;
    font-weight: 700;
    margin-bottom: 15px;
}

.mc-activity-tabs {
    display: flex;
    gap: 10px;
    flex-wrap: wrap;
    margin-bottom: 20px;
}

.mc-activity-tabs a {
    text-decoration: none;
    color: #47708f;
    background: #ffffff;
    border: 1px solid #dce7f2;
    border-radius: 9px;
    padding: 10px 20px;
    font-weight: 600;
}

.mc-activity-tabs a.active {
    color: #ffffff;
    background: #2479c6;
    border-color: #2479c6;
}

.mc-activity-stat {
    background: #ffffff;
    border: 1px solid #e0eaf4;
    border-radius: 15px;
    padding: 20px;
    height: 100%;
}

.mc-activity-stat .stat-icon {
    font-size: 27px;
    margin-bottom: 10px;
}

.mc-activity-stat .stat-label {
    display: block;
    color: #718096;
    font-size: 13px;
    margin-bottom: 7px;
}

.mc-activity-stat .stat-value {
    color: #1768b3;
    font-size: 25px;
    font-weight: 700;
}

.mc-activity-stat small {
    color: #8a9aab;
}

.mc-activity-card {
    background: #ffffff;
    border: 1px solid #e0eaf4;
    border-radius: 16px;
    padding: 22px;
}

.mc-activity-form label {
    display: block;
    font-weight: 600;
    color: #425a72;
    font-size: 14px;
    margin-bottom: 7px;
}

.mc-activity-form input,
.mc-activity-form select,
.mc-activity-form textarea {
    width: 100%;
    padding: 11px 12px;
    border: 1px solid #d8e2ed;
    border-radius: 8px;
    background: #ffffff;
    margin-bottom: 17px;
    color: #34495e;
}

.mc-activity-form input:focus,
.mc-activity-form select:focus,
.mc-activity-form textarea:focus {
    outline: none;
    border-color: #398bd0;
    box-shadow: 0 0 0 3px rgba(57,139,208,.10);
}

.mc-save-activity {
    background: #2479c6;
    color: #ffffff;
    border: none;
    border-radius: 9px;
    padding: 12px 22px;
    font-weight: 600;
    cursor: pointer;
}

.mc-save-activity:hover {
    background: #155e9f;
}

.mc-activity-table {
    width: 100%;
    border-collapse: collapse;
}

.mc-activity-table th,
.mc-activity-table td {
    padding: 13px 10px;
    border-bottom: 1px solid #edf1f6;
    text-align: left;
    font-size: 13px;
}

.mc-activity-table th {
    color: #55718d;
    background: #f5f8fc;
}

.mc-activity-empty {
    padding: 28px;
    text-align: center;
    color: #8291a1;
}

.mc-activity-safety {
    padding: 18px;
    background: #fffaf0;
    border: 1px solid #f1dfb8;
    color: #80632d;
    border-radius: 13px;
    line-height: 1.7;
    font-size: 13px;
}

.mc-activity-safety strong {
    display: block;
    margin-bottom: 6px;
}

@media(max-width: 768px) {
    .mc-activity-page {
        padding: 14px;
    }

    .mc-activity-header {
        padding: 20px;
    }

    .mc-activity-table {
        min-width: 650px;
    }

    .mc-table-scroll {
        overflow-x: auto;
    }
}

</style>


<!-- PAGE HEADER -->

<section class="mc-activity-header">

    <h2>🚶 My Activity & Movement</h2>

    <p>
        Keep track of your daily movement and activity
        during your pregnancy journey.
    </p>

</section>


<!-- SUCCESS AND ERROR MESSAGES -->

<c:if test="${not empty activitySuccess}">

    <div class="alert alert-success">
        <c:out value="${activitySuccess}"/>
    </div>

</c:if>

<c:if test="${not empty activityError}">

    <div class="alert alert-danger">
        <c:out value="${activityError}"/>
    </div>

</c:if>


<!-- DAILY / WEEKLY / MONTHLY TABS -->

<section class="mc-activity-section">

    <h4 class="mc-activity-heading">
        Your Activity Overview
    </h4>

    <div class="mc-activity-tabs">

        <a href="${pageContext.request.contextPath}/physical-activity?period=daily&date=${selectedDate}"
           class="${period == 'daily' ? 'active' : ''}">
            Daily
        </a>

        <a href="${pageContext.request.contextPath}/physical-activity?period=weekly&date=${selectedDate}"
           class="${period == 'weekly' ? 'active' : ''}">
            Weekly
        </a>

        <a href="${pageContext.request.contextPath}/physical-activity?period=monthly&date=${selectedDate}"
           class="${period == 'monthly' ? 'active' : ''}">
            Monthly
        </a>

    </div>

    <div class="mc-activity-card mb-3">

        <form method="get"
              action="${pageContext.request.contextPath}/physical-activity">

            <input type="hidden" name="period" value="${period}"/>

            <div class="row align-items-end">

                <div class="col-md-4">

                    <label for="activityViewDate">
                        Choose a date
                    </label>

                    <input type="date"
                           id="activityViewDate"
                           name="date"
                           value="${selectedDate}"
                           class="form-control"
                           max="<%= java.time.LocalDate.now() %>"/>

                </div>

                <div class="col-md-3">

                    <button type="submit"
                            class="btn btn-outline-primary">
                        View Activity
                    </button>

                </div>

            </div>

        </form>

        <p class="text-muted small mt-3 mb-0">

            Showing records from
            <strong><c:out value="${summary.startDate}"/></strong>
            to
            <strong><c:out value="${summary.endDate}"/></strong>.

        </p>

    </div>

</section>


<!-- ACTIVITY SUMMARY CARDS -->

<section class="mc-activity-section">

    <div class="row g-3">

        <div class="col-md-3 col-6">

            <div class="mc-activity-stat">

                <div class="stat-icon">👣</div>

                <span class="stat-label">
                    Total Steps
                </span>

                <div class="stat-value">
                    <c:out value="${summary.totalSteps}"/>
                </div>

            </div>

        </div>


        <div class="col-md-3 col-6">

            <div class="mc-activity-stat">

                <div class="stat-icon">⏱️</div>

                <span class="stat-label">
                    Active Time
                </span>

                <div class="stat-value">
                    <c:out value="${summary.totalDurationMinutes}"/>
                    <small>min</small>
                </div>

            </div>

        </div>


        <div class="col-md-3 col-6">

            <div class="mc-activity-stat">

                <div class="stat-icon">📍</div>

                <span class="stat-label">
                    Distance Recorded
                </span>

                <div class="stat-value">
                    <c:out value="${summary.totalDistanceKm}"/>
                    <small>km</small>
                </div>

            </div>

        </div>


        <div class="col-md-3 col-6">

            <div class="mc-activity-stat">

                <div class="stat-icon">📅</div>

                <span class="stat-label">
                    Active Days
                </span>

                <div class="stat-value">
                    <c:out value="${summary.activeDays}"/>
                </div>

                <small>
                    Days with recorded activities
                </small>

            </div>

        </div>

    </div>

</section>


<!-- RECORD NEW ACTIVITY -->

<section class="mc-activity-section">

    <h4 class="mc-activity-heading">
        + Record Your Activity
    </h4>

    <div class="mc-activity-card">

        <p class="text-muted small">
            Add an activity you completed. Enter only the
            information you know; steps and distance are optional.
        </p>

        <form method="post"
              action="${pageContext.request.contextPath}/physical-activity/save"
              class="mc-activity-form">

            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}"/>

            <div class="row">

                <div class="col-md-6">

                    <label for="activityDate">
                        Activity Date *
                    </label>

                    <input type="date"
                           id="activityDate"
                           name="activityDate"
                           value="${selectedDate}"
                           max="<%= java.time.LocalDate.now() %>"
                           required/>

                </div>


                <div class="col-md-6">

                    <label for="activityType">
                        Activity Type *
                    </label>

                    <select id="activityType"
                            name="activityType"
                            required>

                        <option value="">
                            Select activity
                        </option>

                        <option value="Walking" >
                            Walking
                        </option>
<!--  
                        <option value="Prenatal Yoga">
                            Prenatal Yoga
                        </option>

                        <option value="Swimming">
                            Swimming
                        </option>

                        <option value="Stretching">
                            Stretching
                        </option>
 																	-->
                        <option value="Other">
                            Other
                        </option>

                    </select>

                </div>


                <div class="col-md-4">

                    <label for="durationMinutes">
                        Duration (Minutes) *
                    </label>

                    <input type="number"
                           id="durationMinutes"
                           name="durationMinutes"
                           min="1"
                           max="1440"
                           placeholder="Example: 25"
                           required/>

                </div>


                <div class="col-md-4">

                    <label for="steps">
                        Steps (Optional)
                    </label>

                    <input type="number"
                           id="steps"
                           name="steps"
                           min="0"
                           placeholder="Example: 3250"/>

                </div>


                <div class="col-md-4">

                    <label for="distanceKm">
                        Distance in KM (Optional)
                    </label>

                    <input type="number"
                           id="distanceKm"
                           name="distanceKm"
                           min="0"
                           step="0.01"
                           placeholder="Example: 2.1"/>

                </div>


                <div class="col-12">

                    <label for="notes">
                        Notes (Optional)
                    </label>

                    <textarea id="notes"
                              name="notes"
                              rows="3"
                              maxlength="500"
                              placeholder="Add any notes about your activity..."></textarea>

                </div>

            </div>

            <button type="submit"
                    class="mc-save-activity">

                Save Activity

            </button>

        </form>

    </div>

</section>


<!-- ACTIVITY HISTORY -->

<section class="mc-activity-section">

    <h4 class="mc-activity-heading">
        Your Activity History
    </h4>

    <div class="mc-activity-card">

        <c:choose>

            <c:when test="${not empty summary.activities}">

                <div class="mc-table-scroll">

                    <table class="mc-activity-table">

                        <thead>

                            <tr>
                                <th>Date</th>
                                <th>Activity</th>
                                <th>Duration</th>
                                <th>Steps</th>
                                <th>Distance</th>
                            </tr>

                        </thead>

                        <tbody>

                            <c:forEach var="activity"
                                       items="${summary.activities}">

                                <tr>

                                    <td>
                                        <c:out value="${activity.activityDate}"/>
                                    </td>

                                    <td>
                                        <c:out value="${activity.activityType}"/>
                                    </td>

                                    <td>
                                        <c:out value="${activity.durationMinutes}"/>
                                        min
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty activity.steps}">
                                                <c:out value="${activity.steps}"/>
                                            </c:when>
                                            <c:otherwise>
                                                Not recorded
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty activity.distanceKm}">
                                                <c:out value="${activity.distanceKm}"/> km
                                            </c:when>
                                            <c:otherwise>
                                                Not recorded
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </div>

            </c:when>


            <c:otherwise>

                <div class="mc-activity-empty">
	

                    <h5>No activity recorded yet</h5>

                    <p>
                        Your activity records will appear here
                        after you save your first activity.
                    </p>

                </div>

            </c:otherwise>

        </c:choose>

    </div>

</section>


<!-- SAFETY INFORMATION -->

<section class="mc-activity-section">

    <div class="mc-activity-safety">

        <strong>💙 A Gentle Reminder About Your Health</strong>

        Physical activity during pregnancy should be appropriate
        for your individual health and pregnancy. Follow the
        recommendations of your healthcare provider.

        MotherCare records activity information. It does not
        prescribe exercise, diagnose health conditions or
        determine whether an activity is medically safe for you.

        Stop activity and seek medical advice if you experience
        concerning symptoms.

    </div>

</section>


<!-- BACK TO DASHBOARD -->

<div class="mt-3">

    <a href="${pageContext.request.contextPath}/dashboard"
       class="btn btn-outline-primary">

        ← Back to Dashboard

    </a>

</div>

</div>