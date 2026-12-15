<%@ page contentType="text/html; charset=UTF-8"

         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:url var="pregnancyCareUrl" value="/pregnancy-care"/>

<c:url var="nutritionUrl" value="/nutrition"/>

<c:url var="profileUrl" value="/profile"/>

<div class="mc-dashboard">

    <style>

        .mc-dashboard {

            padding: 24px;

            color: #263b53;

            background: #f5f8fc;

            font-family: Arial, sans-serif;

        }

        .mc-dashboard * {

            box-sizing: border-box;

        }

        .mc-welcome {

            background: linear-gradient(120deg, #e7f2ff, #f5edff);

            border-radius: 20px;

            padding: 30px;

            margin-bottom: 24px;

            display: flex;

            justify-content: space-between;

            align-items: center;

            gap: 20px;

        }

        .mc-welcome h2 {

            color: #174f89;

            font-size: 27px;

            font-weight: 700;

            margin-bottom: 10px;

        }

        .mc-welcome p {

            color: #52677e;

            margin: 0;

            line-height: 1.6;

        }

        .mc-welcome-icon {

            font-size: 65px;

            background: #ffffff;

            width: 100px;

            height: 100px;

            border-radius: 50%;

            display: flex;

            align-items: center;

            justify-content: center;

            flex-shrink: 0;

        }

        .mc-section {

            margin-bottom: 28px;

        }

        .mc-section-heading {

            margin-bottom: 16px;

        }

        .mc-section-heading h3 {

            font-size: 21px;

            font-weight: 700;

            color: #174f89;

            margin-bottom: 6px;

        }

        .mc-section-heading p {

            color: #718096;

            margin: 0;

            font-size: 14px;

        }

        .mc-pregnancy-card {

            background: #ffffff;

            border: 1px solid #e0eaf5;

            border-radius: 18px;

            padding: 24px;

            box-shadow: 0 4px 16px rgba(35, 75, 120, 0.04);

        }

        .mc-week-label {

            color: #63809d;

            font-size: 12px;

            font-weight: 700;

            letter-spacing: 1px;

        }

        .mc-week-number {

            color: #1768b3;

            font-size: 35px;

            font-weight: 700;

            margin: 8px 0;

        }

        .mc-week-details {

            color: #718096;

            font-size: 14px;

        }

        .mc-trimester-badge {

            display: inline-block;

            background: #e8f4ff;

            color: #1768b3;

            padding: 7px 14px;

            border-radius: 20px;

            font-size: 13px;

            font-weight: 600;

            margin-top: 12px;

        }

        .mc-progress-track {

            width: 100%;

            height: 9px;

            background: #e9eff6;

            border-radius: 20px;

            overflow: hidden;

            margin: 18px 0 8px;

        }

        .mc-progress-fill {

            height: 100%;

            background: linear-gradient(90deg, #5c9ce0, #7c83df);

            border-radius: 20px;

        }

        .mc-progress-caption {

            font-size: 12px;

            color: #718096;

        }

        .mc-date-card {

            background: #f3f8ff;

            border-radius: 14px;

            padding: 18px;

            height: 100%;

        }

        .mc-date-card span {

            display: block;

            color: #718096;

            font-size: 13px;

            margin-bottom: 8px;

        }

        .mc-date-card strong {

            display: block;

            color: #174f89;

            font-size: 21px;

        }

        .mc-date-card small {

            color: #718096;

            display: block;

            margin-top: 6px;

        }

        .mc-habit-grid {

            display: grid;

            grid-template-columns: repeat(3, 1fr);

            gap: 16px;

        }

        .mc-habit-card {

            background: #ffffff;

            border: 1px solid #e4ebf3;

            border-radius: 16px;

            padding: 20px;

            transition: 0.2s ease;

        }

        .mc-habit-card:hover {

            transform: translateY(-3px);

            box-shadow: 0 6px 18px rgba(35, 75, 120, 0.08);

        }

        .mc-habit-icon {

            font-size: 28px;

            margin-bottom: 12px;

        }

        .mc-habit-card h5 {

            color: #174f89;

            font-size: 16px;

            font-weight: 700;

            margin-bottom: 8px;

        }

        .mc-habit-card p {

            font-size: 13px;

            color: #718096;

            line-height: 1.6;

            margin: 0;

        }

        .mc-checklist-card {

            background: #ffffff;

            border: 1px solid #e4ebf3;

            border-radius: 17px;

            padding: 22px;

        }

        .mc-checklist-item {

            display: flex;

            align-items: center;

            gap: 12px;

            padding: 13px 5px;

            border-bottom: 1px solid #edf1f6;

            cursor: pointer;

            color: #44566c;

            font-size: 14px;

        }

        .mc-checklist-item:last-child {

            border-bottom: none;

        }

        .mc-checklist-item input {

            width: 18px;

            height: 18px;

            accent-color: #2584cf;

            cursor: pointer;

        }

        .mc-checklist-item input:checked + span {

            color: #8a9aab;

            text-decoration: line-through;

        }

        .mc-checklist-progress {

            display: flex;

            justify-content: space-between;

            gap: 10px;

            margin-bottom: 10px;

            font-size: 13px;

        }

        .mc-checklist-progress strong {

            color: #23845f;

        }

        .mc-quick-grid {

            display: grid;

            grid-template-columns: repeat(3, 1fr);

            gap: 17px;

        }

        .mc-quick-card {

            background: #ffffff;

            border: 1px solid #e1eaf4;

            border-radius: 17px;

            padding: 22px;

            display: flex;

            flex-direction: column;

            min-height: 205px;

            transition: 0.2s ease;

        }

        .mc-quick-card:hover {

            border-color: #8ab9ed;

            transform: translateY(-3px);

            box-shadow: 0 7px 20px rgba(35, 75, 120, 0.08);

        }

        .mc-quick-icon {

            width: 48px;

            height: 48px;

            border-radius: 13px;

            background: #eaf3ff;

            display: flex;

            align-items: center;

            justify-content: center;

            font-size: 25px;

            margin-bottom: 15px;

        }

        .mc-quick-card h5 {

            color: #174f89;

            font-size: 17px;

            font-weight: 700;

            margin-bottom: 9px;

        }

        .mc-quick-card p {

            color: #718096;

            font-size: 13px;

            line-height: 1.6;

            flex-grow: 1;

        }

        .mc-quick-link {

            display: inline-block;

            color: #1768b3;

            font-size: 14px;

            font-weight: 700;

            text-decoration: none;

            margin-top: 10px;

        }

        .mc-quick-link:hover {

            color: #104b83;

            text-decoration: underline;

        }

        .mc-profile-prompt {

            background: #ffffff;

            border: 1px solid #dce8f5;

            border-radius: 18px;

            padding: 30px;

            text-align: center;

        }

        .mc-profile-prompt h3 {

            color: #174f89;

            margin: 12px 0;

        }

        .mc-primary-btn {

            display: inline-block;

            background: #2479c6;

            color: #ffffff;

            border-radius: 9px;

            padding: 11px 20px;

            text-decoration: none;

            font-weight: 600;

            margin-top: 12px;

        }

        .mc-primary-btn:hover {

            background: #155e9f;

            color: #ffffff;

        }

        .mc-disclaimer {

            background: #fffaf0;

            border: 1px solid #f3dfb5;

            border-radius: 13px;

            padding: 17px;

            color: #80632d;

            font-size: 13px;

            line-height: 1.7;

        }

        .mc-disclaimer strong {

            display: block;

            margin-bottom: 5px;

        }

        .mc-disclaimer p {

            margin: 0;

        }

        @media (max-width: 768px) {

            .mc-dashboard {

                padding: 15px;

            }

            .mc-welcome {

                padding: 22px;

            }

            .mc-welcome h2 {

                font-size: 22px;

            }

            .mc-welcome-icon {

                width: 65px;

                height: 65px;

                font-size: 40px;

            }

            .mc-habit-grid,

            .mc-quick-grid {

                grid-template-columns: 1fr;

            }

        }

        @media (max-width: 480px) {

            .mc-welcome-icon {

                display: none;

            }

        }

    </style>

    <!-- WELCOME SECTION -->

    <section class="mc-welcome">

        <div>

            <h2>Welcome to Your MotherCare Journey 💗</h2>

            <p>

                Every little step matters. Take care of yourself

                and enjoy your pregnancy journey one day at a time.

            </p>

        </div>

        <div class="mc-welcome-icon">

            🤰

        </div>

    </section>

    <!-- SUCCESS / ERROR MESSAGES -->

    <c:if test="${not empty successMessage}">

        <div class="alert alert-success">

            <c:out value="${successMessage}"/>

        </div>

    </c:if>

    <c:if test="${not empty errorMessage}">

        <div class="alert alert-danger">

            <c:out value="${errorMessage}"/>

        </div>

    </c:if>

    <!-- PREGNANCY PROGRESS -->

    <section class="mc-section">

        <div class="mc-section-heading">

            <h3>Your Pregnancy Journey</h3>

            <p>A simple look at how far along you are.</p>

        </div>

        <c:choose>

            <c:when test="${hasPregnancyProfile and not empty pregnancyProgress}">

									<!-- DELIVERY DATE REMINDER -->

									<c:if test="${not empty deliveryReminder}">

									    <div class="mc-delivery-reminder">

									        <h5>Your Delivery Journey</h5>

									        <p>

									            <c:out value="${deliveryReminder}"/>

									        </p>

									        <a href="${pageContext.request.contextPath}/pregnancy-profile"

									           class="mc-delivery-button">

									            Update Pregnancy Status

									        </a>

									    </div>

									</c:if>

                <div class="mc-pregnancy-card">

                    <div class="row g-4 align-items-center">

                        <div class="col-md-7">

                            <span class="mc-week-label">

                                YOUR PREGNANCY PROGRESS

                            </span>

                            <div class="mc-week-number">

                                Week <c:out value="${currentWeekNumber}"/>

                            </div>

                            <div class="mc-week-details">

                                <c:out value="${pregnancyProgress.additionalDays}"/>

                                additional day(s) completed.

                            </div>

                            <div class="mc-trimester-badge">

                                <c:choose>

                                    <c:when test="${pregnancyProgress.trimester == 1}">

                                        First Trimester

                                    </c:when>

                                    <c:when test="${pregnancyProgress.trimester == 2}">

                                        Second Trimester

                                    </c:when>

                                    <c:otherwise>

                                        Third Trimester

                                    </c:otherwise>

                                </c:choose>

                            </div>

                            <c:set var="progressPercent"

                                   value="${currentWeekNumber * 100 / 40}"/>

                            <div class="mc-progress-track">

                                <div class="mc-progress-fill"

                                     style="width: ${progressPercent > 100 ? 100 : progressPercent}%;">

                                </div>

                            </div>

                            <div class="mc-progress-caption">

                                Your estimated pregnancy progress

                            </div>

                        </div>

                        <div class="col-md-5">

                            <div class="mc-date-card mb-3">

                                <span>📅 Your estimated due date</span>

                                <strong>

                                    <c:out value="${pregnancyProgress.expectedDueDate}"/>

                                </strong>

                                <small>

                                    This date is an estimate. Your doctor

                                    can help confirm your due date.

                                </small>

                            </div>

                            <div class="mc-date-card">

                                <span>⏳ Time until your due date</span>

                                <strong>

                                    <c:out value="${pregnancyProgress.remainingDays}"/>

                                    days

                                </strong>

                                <small>

                                    Estimated time remaining

                                </small>

                            </div>

                        </div>

                    </div>

                </div>

            </c:when>

            <%-- COMPLETED PREGNANCY DASHBOARD --%>

<c:when test="${pregnancyCompleted}">

    <section class="mc-delivery-success">

        <span class="mc-delivery-eyebrow">

            PREGNANCY JOURNEY COMPLETED

        </span>

        <h2>Welcome, Little One!</h2>

        <p>

            Congratulations on your baby's arrival,

            <c:out value="${userName}"/>.

        </p>

        <p>

            MotherCare wishes you and your baby

            good health, happiness and a beautiful

            journey ahead.

        </p>

        <div class="mc-delivery-info">

            <div>

                <small>Pregnancy Outcome</small>

                <strong class="mc-status-delivered">

                    Delivered

                </strong>

            </div>

            <div>

                <small>Actual Delivery Date</small>

                <strong>

                    <c:out value="${completedPregnancy.actualDeliveryDate}"/>

                </strong>

            </div>

            <div>

                <small>Pregnancy Profile</small>

                <strong class="mc-status-inactive">

                    Inactive

                </strong>

            </div>

        </div>

        <div class="mc-delivery-actions">

            <a href="${pageContext.request.contextPath}/nutrition"

               class="mc-delivery-button">

                Explore Baby Nutrition

            </a>

            <a href="${pageContext.request.contextPath}/pregnancy-profile"

               class="mc-delivery-outline-button">

                View Pregnancy History

            </a>

        </div>

    </section>

</c:when>

<c:when test="${hasPregnancyProfile}">

    <div class="mc-delivery-card">

        <h4>Pregnancy Profile Active</h4>

        <p>

            <c:out value="${deliveryReminder}"/>

        </p>

        <p>

            <c:out value="${calculationError}"/>

        </p>

        <a href="${pageContext.request.contextPath}/pregnancy-profile"

           class="mc-delivery-button">

            View Pregnancy Profile

        </a>

    </div>

</c:when>

                <c:otherwise>
                <div class="mc-profile-prompt">

                    <div style="font-size: 45px;"></div>

                    <h3>Let's Get Your Pregnancy Tracking Started</h3>

                    <p class="text-muted">

                        Add your pregnancy information to see your

                        current week, trimester and estimated due date.

                    </p>

                    <a href="${pageContext.request.contextPath}/pregnancy-profile"

                       class="mc-primary-btn">

                        Add Pregnancy Details

                    </a>

                </div>

            </c:otherwise>

        </c:choose>

    </section>

    <!-- DAILY HEALTH REMINDERS -->

    <section class="mc-section">

        <div class="mc-section-heading">

            <h3>A Little Reminder for Today </h3>

            <p>Small, healthy habits for your daily routine.</p>

        </div>

        <div class="mc-habit-grid">

            <div class="mc-habit-card">

                <div class="mc-habit-icon">💧</div>

                <h5>Stay Hydrated</h5>

                <p>

                    Keep water nearby and drink regularly

                    throughout the day.

                </p>

            </div>

            <div class="mc-habit-card">

                <div class="mc-habit-icon">🥗</div>

                <h5>Enjoy Balanced Meals</h5>

                <p>

                    Include a variety of nutritious foods

                    in your daily meals.

                </p>

            </div>

<div class="col-md-4">

    <a href="${pageContext.request.contextPath}/physical-activity"

       class="mc-activity-card-link">

        <div class="mc-info-card mc-reminder-card mc-activity-clickable">

            <div class="mc-reminder-icon">

                🚶

            </div>

            <h5>Gentle Activity</h5>

            <p>

                Track your daily movement, walking time

                and activity progress.

            </p>

            <span class="mc-reminder-label">

               <b >VIEW MY ACTIVITY → </b> 

            </span>

        </div>

    </a>

</div>

<style>

    .mc-activity-card-link {

        display: block;

        height: 105%;

        width: 400%;

        color: inherit;

        text-decoration: none;

    }

    .mc-activity-clickable {

        height: 100%;

        width: 75%;

        cursor: pointer;

        transition: transform 0.2s ease,

                    box-shadow 0.2s ease,

                    border-color 0.2s ease;

    }

    .mc-activity-clickable:hover {

        transform: translateY(-4px);

        border-color: #8ab9ed;

        box-shadow: 0 7px 20px rgba(35, 75, 120, 0.10);

    }

    .mc-activity-clickable h5 {

        color: #174f89;

    }

</style>

        </div>

    </section>

    <!-- DAILY CHECKLIST -->

    <section class="mc-section">

        <div class="mc-section-heading">

            <h3>Your Daily Healthy Habits</h3>

            <p>Tick the activities you have completed today.</p>

        </div>

        <div class="mc-checklist-card">

            <div class="mc-checklist-progress">

                <span>Today's progress</span>

                <strong id="mcChecklistCount">

                    0 of 5 completed

                </strong>

            </div>

            <div class="mc-progress-track">

                <div class="mc-progress-fill"

                     id="mcChecklistBar"

                     style="width: 0%;">

                </div>

            </div>

            <label class="mc-checklist-item">

                <input type="checkbox" class="mc-daily-task">

                <span>Drink enough water throughout the day.</span>

            </label>

            <label class="mc-checklist-item">

                <input type="checkbox" class="mc-daily-task">

                <span>Eat balanced and nutritious meals.</span>

            </label>

            <label class="mc-checklist-item">

                <input type="checkbox" class="mc-daily-task">

                <span>Take adequate rest and sleep.</span>

            </label>

            <label class="mc-checklist-item">

                <input type="checkbox" class="mc-daily-task">

                <span>Follow your healthcare provider's recommendations.</span>

            </label>

            <label class="mc-checklist-item">

                <input type="checkbox" class="mc-daily-task">

                <span>Attend scheduled medical appointments.</span>

            </label>

        </div>

    </section>

    <!-- QUICK ACCESS -->

    <section class="mc-section">

        <div class="mc-section-heading">

            <h3>Explore MotherCare 💗</h3>

            <p>Choose what you would like to do next.</p>

        </div>

        <div class="mc-quick-grid">

            <div class="mc-quick-card">

                <div class="mc-quick-icon">🤰</div>

                <h5>Pregnancy Care</h5>

                <p>

                    Follow your pregnancy week by week and

                    explore helpful guidance for each stage.

                </p>

                <a href="${pregnancyCareUrl}"

                   class="mc-quick-link">

                    Explore Pregnancy Care →

                </a>

            </div>

            <div class="mc-quick-card">

                <div class="mc-quick-icon">🥑</div>

                <h5>Nutrition & Healthy Eating</h5>

                <p>

                    Discover healthy food choices, meal ideas

                    and pregnancy nutrition guidance.

                </p>

                <a href="${nutritionUrl}"

                   class="mc-quick-link">

                    Explore Nutrition →

                </a>

            </div>

            <div class="mc-quick-card">

                <div class="mc-quick-icon">👤</div>

                <h5>My Profile</h5>

                <p>

                    View or update your personal details

                    and pregnancy information.

                </p>

                <a href="${profileUrl}"

                   class="mc-quick-link">

                    View My Profile →

                </a>

            </div>

        </div>

    </section>

    <!-- MEDICAL DISCLAIMER -->

    <section class="mc-disclaimer">

        <strong>💙 A Note About Your Health</strong>

        <p>

            MotherCare provides general pregnancy information

            and personal tracking support. It does not replace

            medical advice, diagnosis or treatment. Every

            pregnancy is different. Always consult your

            healthcare provider about your individual needs.

        </p>

    </section>

</div>

<!-- DAILY CHECKLIST INTERACTION -->

<script>

(function () {

    const dashboard = document.querySelector(".mc-dashboard");

    if (!dashboard) {

        return;

    }

    const tasks = dashboard.querySelectorAll(".mc-daily-task");

    const countLabel = dashboard.querySelector("#mcChecklistCount");

    const progressBar = dashboard.querySelector("#mcChecklistBar");

    function updateChecklist() {

        let completed = 0;

        tasks.forEach(function (task) {

            if (task.checked) {

                completed++;

            }

        });

        const total = tasks.length;

        const percentage = total === 0

            ? 0

            : (completed / total) * 100;

        countLabel.textContent =

            completed + " of " + total + " completed";

        progressBar.style.width = percentage + "%";

    }

    tasks.forEach(function (task) {

        task.addEventListener("change", updateChecklist);

    });

    updateChecklist();

})();

</script>
