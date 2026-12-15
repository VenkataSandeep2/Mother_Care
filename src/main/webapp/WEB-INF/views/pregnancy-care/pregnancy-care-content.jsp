
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="mc-pregnancy-care">

    <!-- PAGE HEADER -->

    <section class="mc-care-header">

        <div>
            <span class="mc-care-eyebrow">
                YOUR PREGNANCY JOURNEY
            </span>

            <h2>Pregnancy Care</h2>

            <p>
                Follow your pregnancy progress and explore
                weekly care information.
            </p>
        </div>

        <div class="mc-care-header-icon">
            ♡
        </div>

    </section>


    <!-- SUCCESS MESSAGE -->

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">
            <c:out value="${successMessage}"/>
        </div>
    </c:if>


    <!-- ERROR MESSAGE -->

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">
            <c:out value="${errorMessage}"/>
        </div>
    </c:if>


    <!-- PREGNANCY PROFILE REQUIRED -->

    <c:if test="${not hasPregnancyProfile}">

        <div class="mc-care-no-profile">

            <h4>Start Your Pregnancy Tracking</h4>

            <p>
                Add your Last Menstrual Period (LMP) date
                or your doctor's estimated due date to
                calculate your pregnancy progress.
            </p>

            <a href="${pageContext.request.contextPath}/pregnancy-profile"
               class="btn mc-care-primary-btn">

                Add Pregnancy Profile

            </a>

        </div>

    </c:if>


    <!-- PREGNANCY OVERVIEW -->

    <c:if test="${hasPregnancyProfile}">

        <section class="mc-care-overview">

            <div class="mc-care-section-heading">
                <h4>Your Pregnancy Overview</h4>
                <p>Your current pregnancy progress.</p>
            </div>

            <c:if test="${not empty calculationError}">
                <div class="alert alert-warning">
                    <c:out value="${calculationError}"/>
                </div>
            </c:if>

            <c:if test="${not empty pregnancyProgress}">

                <div class="row g-3">

                    <div class="col-md-3 col-sm-6">

                        <div class="mc-care-stat-card">

                            <span>Current Week</span>

                            <strong>
                                ${currentWeekNumber}
                            </strong>

                            <small>Out of 40 weeks</small>

                        </div>

                    </div>

                    <div class="col-md-3 col-sm-6">

                        <div class="mc-care-stat-card">

                            <span>Additional Days</span>

                            <strong>
                                ${pregnancyProgress.additionalDays}
                            </strong>

                            <small>Days into this week</small>

                        </div>

                    </div>

                    <div class="col-md-3 col-sm-6">

                        <div class="mc-care-stat-card">

                            <span>Trimester</span>

                            <strong>
                                ${pregnancyProgress.trimester}
                            </strong>

                            <small>Current trimester</small>

                        </div>

                    </div>

                    <div class="col-md-3 col-sm-6">

                        <div class="mc-care-stat-card">

                            <span>Remaining Days</span>

                            <strong>
                                ${pregnancyProgress.remainingDays}
                            </strong>

                            <small>Estimated days to due date</small>

                        </div>

                    </div>

                </div>

                <div class="mc-care-due-date">

                    <strong>Expected Due Date:</strong>

                    ${pregnancyProgress.expectedDueDate}

                    <small>
                        This is an estimate. Follow your
                        healthcare professional's assessment.
                    </small>

                </div>

            </c:if>

        </section>

    </c:if>


    <!-- WEEK SELECTOR -->

    <section class="mc-care-week-section">

        <div class="mc-care-section-heading">

            <h4>Week-by-Week Pregnancy Tracking</h4>

            <p>
                Select a week to explore its pregnancy care information.
            </p>

        </div>

        <div class="mc-care-week-grid">

            <c:forEach begin="1" end="40" var="week">

                <a href="${pageContext.request.contextPath}/pregnancy-care/week/${week}"
                   class="mc-care-week-link
                   ${selectedWeek == week ? 'active' : ''}
                   ${currentWeekNumber == week ? 'current' : ''}">

                    Week ${week}

                </a>

            </c:forEach>

        </div>

    </section>


    <!-- SELECTED WEEK CONTENT -->

    <section class="mc-care-content-section">

        <div class="mc-care-section-heading">

            <span class="mc-care-eyebrow">
                WEEKLY GUIDANCE
            </span>

            <h4>Pregnancy Week ${selectedWeek}</h4>

        </div>

        <c:choose>

            <c:when test="${not empty weekContent}">

                <div class="mc-care-info-grid">

                <c:if test="${not empty weekContent.warningSigns}">

                    <div class="mc-care-warning-card">

                        <h5>Warning Signs</h5>

                        <p class="mc-care-content-text">
                            <c:out value="${weekContent.warningSigns}"/>
                        </p>

                    </div>

                </c:if>
                </div>

            </c:when>

            <c:otherwise>

                <div class="mc-care-empty-content">

                    <h5>Weekly Content Coming Soon</h5>

                    <p>
                        Information for Week ${selectedWeek}
                        has not been published yet.
                    </p>

                    <p>
                        Please follow your healthcare professional's
                        advice in the meantime.
                    </p>

                </div>

            </c:otherwise>

        </c:choose>

    </section>



    <!-- ====================================== -->
    <!-- DAY-WISE FOOD SCHEDULE -->
    <!-- ====================================== -->

    <section class="mc-food-schedule-section">

        <div class="mc-care-section-heading">

            <span class="mc-care-eyebrow">
                WEEKLY NUTRITION PLANNER
            </span>

            <h4>Week ${selectedWeek} – Daily Food Schedule</h4>

            <p>
                Select a day to view its recommended meal schedule.
            </p>

        </div>

        <!-- DAY SELECTOR -->

        <div class="mc-food-day-grid">

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Monday"
               class="mc-food-day-link ${selectedDay eq 'Monday' ? 'active' : ''}">
                Monday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Tuesday"
               class="mc-food-day-link ${selectedDay eq 'Tuesday' ? 'active' : ''}">
                Tuesday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Wednesday"
               class="mc-food-day-link ${selectedDay eq 'Wednesday' ? 'active' : ''}">
                Wednesday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Thursday"
               class="mc-food-day-link ${selectedDay eq 'Thursday' ? 'active' : ''}">
                Thursday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Friday"
               class="mc-food-day-link ${selectedDay eq 'Friday' ? 'active' : ''}">
                Friday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Saturday"
               class="mc-food-day-link ${selectedDay eq 'Saturday' ? 'active' : ''}">
                Saturday
            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/Sunday"
               class="mc-food-day-link ${selectedDay eq 'Sunday' ? 'active' : ''}">
                Sunday
            </a>

        </div>

        <!-- FOOD SCHEDULE CONTENT -->

        <c:choose>

            <c:when test="${empty selectedDay}">

                <div class="mc-food-empty-card">

                    <h5>Select a Day</h5>

                    <p>
                        Choose Monday to Sunday to view
                        the food schedule for Week ${selectedWeek}.
                    </p>

                </div>

            </c:when>

            <c:when test="${not empty foodSchedule}">

                <div class="mc-food-selected-day">

                    <div class="mc-food-day-heading">

                        <div>
                            <span>SELECTED DAY</span>

                            <h5>
                                ${foodSchedule.dayOfWeek}
                            </h5>
                        </div>

                        <span class="mc-food-week-label">
                            Week ${selectedWeek}
                        </span>

                    </div>

                    <c:if test="${not empty foodSchedule.dayDescription}">

                        <p class="mc-food-day-description">
                            <c:out value="${foodSchedule.dayDescription}"/>
                        </p>

                    </c:if>

                    <c:choose>

                        <c:when test="${not empty foodSchedule.foodItems}">
						
<form id="foodSelectionForm"
      method="post"
      action="${pageContext.request.contextPath}/pregnancy-care/food-selection/save">

    <input type="hidden"
           name="${_csrf.parameterName}"
           value="${_csrf.token}"/>

    <input type="hidden"
           name="weekNumber"
           value="${selectedWeek}"/>

    <input type="hidden"
           name="dayOfWeek"
           value="${selectedDay}"/>
<c:set var="allMealsAvailable" value="${not empty mealTypes}"/>
<div class="mc-food-meal-grid">
<c:forEach var="meal" items="${mealTypes}">
<div class="mc-food-meal-card">

            <div class="mc-food-meal-top">

                <span class="mc-food-meal-type">

                    <c:choose>

                        <c:when test="${meal eq 'BREAKFAST'}">
                            Breakfast / Tiffin
                        </c:when>

                        <c:when test="${meal eq 'FRUITS'}">
                            Fruits
                        </c:when>

                        <c:when test="${meal eq 'LUNCH'}">
                            Lunch
                        </c:when>

                        <c:when test="${meal eq 'EVENING_SNACK'}">
                            Evening Snacks
                        </c:when>

                        <c:otherwise>
                            Dinner
                        </c:otherwise>

                    </c:choose>

                </span>

            </div>

            <p class="text-muted small">
                Select one food option.
            </p>

            <c:set var="optionAvailable" value="${false}"/>

            <c:forEach var="food"
                       items="${foodSchedule.foodItems}">

                <c:if test="${food.active and food.mealType eq meal}">

                    <c:set var="optionAvailable" value="${true}"/>

                    <label class="mc-food-option">

                        <input type="radio"
                               name="${meal}"
                               value="${food.foodItemId}"
                               ${savedFoodIds[meal] eq food.foodItemId ? 'checked="checked"' : ''}
                               required/>

                        <span>
                            <c:out value="${food.foodName}"/>
                        </span>

                    </label>

                </c:if>

            </c:forEach>

            <c:if test="${not optionAvailable}">
                <c:set var="allMealsAvailable" value="${false}"/>
                <p class="text-muted">
                    No food options published.
                </p>
            </c:if>

        </div>

    </c:forEach>

    <!-- FOODS TO AVOID CARD -->

    <div class="mc-food-avoid-card">

        <h5>Foods to Avoid</h5>

        <ul>
            <li>Raw or undercooked eggs and meat</li>
            <li>Unpasteurised milk products</li>
            <li>Raw sprouts</li>
            <li>High-mercury fish</li>
            <li>Alcohol</li>
        </ul>

        <small>
            Consult your healthcare professional for
            individual dietary guidance.
        </small>

    </div>

</div>

<div class="mt-4">

    <button type="submit"
            class="btn btn-primary"
        ${not hasPregnancyProfile or not allMealsAvailable ? 'disabled' : ''}>

        Continue with Selected Foods

    </button>

</div>

</form>
<c:if test="${not hasPregnancyProfile}"><p class="text-muted">Create a pregnancy profile to save foods.</p></c:if>
<c:if test="${not allMealsAvailable}"><p class="text-muted">Food options are not yet available for every meal.</p></c:if>

						

                        </c:when>

                        <c:otherwise>

                            <div class="mc-food-empty-card">

                                <h5>No Food Items Available</h5>

                                <p>
                                    Food suggestions for this day
                                    have not been added yet.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </div>

            </c:when>

            <c:otherwise>

                <div class="mc-food-empty-card">

                    <h5>Daily Food Schedule Coming Soon</h5>

                    <p>
                        <c:out value="${foodScheduleMessage}"/>
                    </p>

                    <p>
                        Please follow your healthcare professional's
                        dietary guidance.
                    </p>

                </div>

            </c:otherwise>

        </c:choose>

    </section>

    <!-- SAVED FOOD TRACKER -->
    <c:if test="${hasPregnancyProfile}">
        <section id="selected-food-plan" class="mc-selected-food-section">
            <h4>My Selected Food Plan - Week ${selectedWeek}</h4>
            <p>Review saved foods and record completed meals.</p>
            <c:if test="${not empty foodSuccessMessage}"><div class="alert alert-success"><c:out value="${foodSuccessMessage}"/></div></c:if>
            <c:if test="${not empty foodErrorMessage}"><div class="alert alert-danger"><c:out value="${foodErrorMessage}"/></div></c:if>
            <div class="mc-food-progress-card">
                <div class="mc-food-progress-heading"><strong>Weekly Food Progress</strong><strong>${weeklyFoodPercentage}%</strong></div>
                <div class="mc-food-progress-track" role="progressbar" aria-label="Weekly tracking progress" aria-valuemin="0" aria-valuemax="100" aria-valuenow="${weeklyFoodPercentage}"><div class="mc-food-progress-fill" style="width:${weeklyFoodPercentage}%"></div></div>
                <p>${weeklyCompletedFoods} of 35 meal slots completed</p>
                <small>Tracking completion only, not a nutritional or health score.</small>
            </div>
            <div class="mc-food-tracking-days">
                <c:forEach var="day" items="${foodTrackingDays}">
                    <a class="mc-tracking-day ${selectedDay eq day ? 'active' : ''} ${weeklyDayProgress[day] eq 100 ? 'day-completed' : ''}" href="${pageContext.request.contextPath}/pregnancy-care/week/${selectedWeek}/day/${day}#selected-food-plan">
                        <strong>${day}</strong>
                        <small class="mc-tracking-date">

    <c:out value="${weeklyDates[day]}"/>

</small>
                        <span>${weeklyDayProgress[day]}%</span><small>${weeklyDayProgress[day] eq 100 ? 'Completed' : 'Pending'}</small>
                    </a>
                </c:forEach>
            </div>
            <c:choose>
                <c:when test="${empty selectedDay}"><p>Select a day to view or update its saved foods.</p></c:when>
                <c:otherwise>
                    <div class="mc-food-progress-heading"><h5>${selectedDay} - Selected Foods</h5><strong>${dailyFoodPercentage}%</strong></div>
                    <div class="mc-food-progress-track" role="progressbar" aria-label="Daily tracking progress" aria-valuemin="0" aria-valuemax="100" aria-valuenow="${dailyFoodPercentage}"><div class="mc-food-progress-fill" style="width:${dailyFoodPercentage}%"></div></div>
                    <c:if test="${empty dailyFoodSelections}"><p class="mt-3">No foods saved for this day. Select foods above and continue.</p></c:if>
                    <c:forEach var="selection" items="${dailyFoodSelections}">
                        <div class="mc-selected-food-row ${selection.completed ? 'food-completed' : ''}">
                            <div class="mc-selected-food-details">
                                <small><c:out value="${selection.mealType}"/></small>
                                <span class="mc-selected-food-name"><c:out value="${selection.foodName}"/></span>
                                <small>${selection.completed ? 'Completed' : 'Pending'}</small>
                            </div>
                            <form method="post" action="${pageContext.request.contextPath}/pregnancy-care/food-selection/complete">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                <input type="hidden" name="selectionId" value="${selection.selectionId}"/>
                                <input type="hidden" name="weekNumber" value="${selectedWeek}"/>
                                <input type="hidden" name="dayOfWeek" value="${selectedDay}"/>
                                <input type="hidden" name="completed" value="${not selection.completed}"/>
                                <button type="submit" class="btn btn-sm ${selection.completed ? 'btn-outline-secondary' : 'btn-outline-success'}">${selection.completed ? 'Undo' : 'Mark Completed'}</button>
                            </form>
                        </div>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
            
<!-- ==========================================
     COMPLETE WEEK FOOD HISTORY
========================================== -->

<details id="weekly-food-history"
         class="mc-weekly-food-history"
         open>

    <summary>

        View Complete Week Food History

    </summary>

    <div class="mc-week-history-heading">

        <h5>
            Week ${selectedWeek} - Food History
        </h5>

        <p>
            View your selected foods, scheduled dates
            and completion history.
        </p>

    </div>

    <!-- DATE FILTER -->

    <div class="mc-history-filter">

        <label for="foodHistoryDate">

            Filter by Date

        </label>

        <select id="foodHistoryDate"
                class="form-select"
                onchange="filterWeeklyFoodHistory()">

            <option value="ALL">

                All Week Dates

            </option>

            <c:forEach var="day"
                       items="${foodTrackingDays}">

                <option value="${day}">

                    ${day} -
                    <c:out value="${weeklyDates[day]}"/>

                </option>

            </c:forEach>

        </select>

    </div>

    <!-- WEEKLY HISTORY TABLE -->

    <div class="table-responsive">

        <table id="weeklyFoodHistoryTable"
               class="table mc-food-history-table align-middle">

            <thead>

                <tr>

                    <th>Day</th>

                    <th>Scheduled Date</th>

                    <th>Meal</th>

                    <th>Selected Food</th>

                    <th>Status</th>

                    <th>Completed At</th>

                    <th>Action</th>

                </tr>

            </thead>

            <tbody>

                <c:forEach var="day"
                           items="${foodTrackingDays}">

                    <c:forEach var="food"
                               items="${weeklyFoodSelections}">

                        <c:if test="${food.dayOfWeek eq day}">

                            <tr data-food-day="${day}"
                                class="mc-food-history-row
                                ${food.completed
                                    ? 'food-completed'
                                    : ''}">

                                <!-- DAY -->

                                <td>

                                    ${day}

                                </td>

                                <!-- SCHEDULED DATE -->

                                <td class="mc-history-date">

                                    <c:out
                                        value="${weeklyDates[day]}"/>

                                </td>

                                <!-- MEAL TYPE -->

                                <td>

                                    <c:choose>

                                        <c:when test="${food.mealType eq 'BREAKFAST'}">

                                            Breakfast

                                        </c:when>

                                        <c:when test="${food.mealType eq 'FRUITS'}">

                                            Fruits

                                        </c:when>

                                        <c:when test="${food.mealType eq 'LUNCH'}">

                                            Lunch

                                        </c:when>

                                        <c:when test="${food.mealType eq 'EVENING_SNACK'}">

                                            Evening Snacks

                                        </c:when>

                                        <c:when test="${food.mealType eq 'DINNER'}">

                                            Dinner

                                        </c:when>

                                        <c:otherwise>

                                            <c:out value="${food.mealType}"/>

                                        </c:otherwise>

                                    </c:choose>

                                </td>

                                <!-- SELECTED FOOD -->

                                <td class="mc-selected-food-name">

                                    <c:out value="${food.foodName}"/>

                                </td>

                                <!-- COMPLETION STATUS -->

                                <td>

                                    <span class="mc-history-status
                                        ${food.completed
                                            ? 'completed'
                                            : 'pending'}">

                                        ${food.completed
                                            ? 'Completed'
                                            : 'Pending'}

                                    </span>

                                </td>

                                <!-- COMPLETION DATE AND TIME -->

                                <td class="mc-history-date">

                                    <c:out
                                        value="${foodCompletionDates[food.selectionId]}"/>

                                </td>

                                <!-- MARK COMPLETED / UNDO -->

                                <td>

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/pregnancy-care/food-selection/complete"
                                          class="mc-history-action-form">

                                        <!-- CSRF TOKEN -->

                                        <input type="hidden"
                                               name="${_csrf.parameterName}"
                                               value="${_csrf.token}"/>

                                        <!-- FOOD SELECTION ID -->

                                        <input type="hidden"
                                               name="selectionId"
                                               value="${food.selectionId}"/>

                                        <!-- PREGNANCY WEEK -->

                                        <input type="hidden"
                                               name="weekNumber"
                                               value="${selectedWeek}"/>

                                        <!-- SELECTED DAY -->

                                        <input type="hidden"
                                               name="dayOfWeek"
                                               value="${food.dayOfWeek}"/>

                                        <!-- COMPLETION STATUS -->

                                        <input type="hidden"
                                               name="completed"
                                               value="${not food.completed}"/>

                                        <button type="submit"
                                                class="mc-history-action-btn
                                                ${food.completed
                                                    ? 'undo-btn'
                                                    : 'complete-btn'}">

                                            ${food.completed
                                                ? 'Undo'
                                                : 'Mark Completed'}

                                        </button>

                                    </form>

                                </td>

                            </tr>

                        </c:if>

                    </c:forEach>

                </c:forEach>

                <!-- EMPTY RECORD MESSAGE -->

                <tr id="emptyFoodHistoryRow"
                    style="${empty weeklyFoodSelections
                        ? ''
                        : 'display:none;'}">

                    <td colspan="7"
                        class="text-center text-muted">

                        No food selections available
                        for the selected date.

                    </td>

                </tr>

            </tbody>

        </table>

    </div>

</details>

<!-- ==========================================
     FILTER WEEKLY FOOD HISTORY
========================================== -->

<script>

function filterWeeklyFoodHistory() {

    const selectedDay =
        document.getElementById(
            "foodHistoryDate"
        ).value;

    const rows =
        document.querySelectorAll(
            "#weeklyFoodHistoryTable .mc-food-history-row"
        );

    let visibleRows = 0;

    rows.forEach(function(row) {

        const foodDay =
            row.getAttribute("data-food-day");

        const showRow =
            selectedDay === "ALL"
            || foodDay === selectedDay;

        row.style.display =
            showRow ? "" : "none";

        if (showRow) {

            visibleRows++;

        }

    });

    document.getElementById(
        "emptyFoodHistoryRow"
    ).style.display =
        visibleRows === 0 ? "" : "none";

}

</script>

        </section>
    </c:if>

    <!-- SYMPTOM TRACKER -->

    <c:if test="${hasPregnancyProfile}">

        <section class="mc-care-symptom-section">

            <div class="mc-care-section-heading">

                <h4>Pregnancy Symptom Tracker</h4>

                <p>
                    Record symptoms you experience and keep
                    a history to discuss with your healthcare provider.
                </p>

            </div>

            <div class="mc-care-symptom-card">

                <form method="post"
                      action="${pageContext.request.contextPath}/pregnancy-care/symptoms">

                    <input type="hidden"
                           name="${_csrf.parameterName}"
                           value="${_csrf.token}"/>

                    <div class="row g-3">

                        <div class="col-md-6">

                            <label class="form-label">
                                Symptom Name
                            </label>

                            <input type="text"
                                   name="symptomName"
                                   class="form-control"
                                   maxlength="100"
                                   placeholder="Enter symptom"
                                   required>

                        </div>

                        <div class="col-md-6">

                            <label class="form-label">
                                Severity
                            </label>

                            <select name="severity"
                                    class="form-select"
                                    required>

                                <option value="">
                                    Select severity
                                </option>

                                <option value="Mild">Mild</option>

                                <option value="Moderate">
                                    Moderate
                                </option>

                                <option value="Severe">
                                    Severe
                                </option>

                            </select>

                        </div>

                        <div class="col-md-6">

                            <label class="form-label">
                                Date Experienced
                            </label>

                            <input type="date"
                                   name="experiencedOn"
                                   class="form-control"
                                   required>

                        </div>

                        <div class="col-12">

                            <label class="form-label">
                                Additional Notes
                            </label>

                            <textarea name="notes"
                                      class="form-control"
                                      rows="3"
                                      maxlength="3000"
                                      placeholder="Add any additional details"></textarea>

                        </div>

                    </div>

                    <div class="text-end mt-3">

                        <button type="submit"
                                class="btn mc-care-primary-btn">

                            Save Symptom

                        </button>

                    </div>

                </form>

            </div>


            <!-- SYMPTOM HISTORY -->

            <div class="mc-care-history-card">

                <h5>Previous Symptom Records</h5>

                <c:choose>

                    <c:when test="${not empty symptomLogs}">

                        <div class="table-responsive">

                            <table class="table align-middle">

                                <thead>
                                    <tr>
                                        <th>Date</th>
                                        <th>Symptom</th>
                                        <th>Severity</th>
                                        <th>Notes</th>
                                    </tr>
                                </thead>

                                <tbody>

                                    <c:forEach var="log"
                                               items="${symptomLogs}">

                                        <tr>

                                            <td>
                                                <c:out value="${log.experiencedOn}"/>
                                            </td>

                                            <td>
                                                <c:out value="${log.symptomName}"/>
                                            </td>

                                            <td>
                                                <c:out value="${log.severity}"/>
                                            </td>

                                            <td>
                                                <c:out value="${log.notes}"/>
                                            </td>

                                        </tr>

                                    </c:forEach>

                                </tbody>

                            </table>

                        </div>

                    </c:when>

                    <c:otherwise>

                        <p class="text-muted">
                            No symptom records have been added yet.
                        </p>

                    </c:otherwise>

                </c:choose>

            </div>

        </section>

    </c:if>


    <!-- MEDICAL DISCLAIMER -->

    <div class="mc-care-disclaimer">

        <strong>Important Health Information</strong>

        <p>
            MotherCare provides general educational information
            and personal tracking tools. It does not diagnose
            medical conditions or replace professional medical care.
            Contact your healthcare provider about concerning symptoms.
            Seek urgent medical help for severe or sudden symptoms.
        </p>

    </div>

</div>
