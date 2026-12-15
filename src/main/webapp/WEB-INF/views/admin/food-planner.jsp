
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container-fluid py-4 mc-admin-page">

    <h2 class="text-primary fw-bold">
        Pregnancy Food Planner
    </h2>

    <p class="text-muted">
        Manage week-wise and day-wise pregnancy meal options.
    </p>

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

    <!-- WEEK AND DAY FILTER -->

    <div class="card border-0 shadow-sm mb-4">
        <div class="card-body">

            <form method="get"
                  action="${pageContext.request.contextPath}/admin/food-plans">

                <div class="row g-3">

                    <div class="col-md-5">

                        <label class="form-label">
                            Pregnancy Week
                        </label>

                        <select name="week"
                                class="form-select">

                            <c:forEach begin="1" end="40" var="week">

                                <option value="${week}"
                                    ${selectedWeek == week ? 'selected' : ''}>
                                    Week ${week}
                                </option>

                            </c:forEach>

                        </select>

                    </div>

                    <div class="col-md-5">

                        <label class="form-label">Day</label>

                        <select name="day" class="form-select">

                            <c:forEach var="day" items="${days}">

                                <option value="${day}"
                                    ${selectedDay eq day ? 'selected' : ''}>
                                    ${day}
                                </option>

                            </c:forEach>

                        </select>

                    </div>

                    <div class="col-md-2 d-flex align-items-end">

                        <button class="btn btn-primary w-100">
                            View
                        </button>

                    </div>

                </div>

            </form>

        </div>
    </div>

    <!-- ADD FOOD OPTIONS -->

    <div class="card border-0 shadow-sm mb-4">
        <div class="card-body p-4">

            <h5>
                Week ${selectedWeek} -
                <c:out value="${selectedDay}"/>
            </h5>

            <form method="post"
                  action="${pageContext.request.contextPath}/admin/food-plans/save">

                <input type="hidden"
                       name="${_csrf.parameterName}"
                       value="${_csrf.token}"/>

                <input type="hidden"
                       name="week"
                       value="${selectedWeek}"/>

                <input type="hidden"
                       name="day"
                       value="${selectedDay}"/>

                <div class="row g-3">

                    <div class="col-md-6">

                        <label class="form-label">
                            Meal Type
                        </label>

                        <select name="mealType"
                                class="form-select" required>

                            <c:forEach var="meal" items="${mealTypes}">
                                <option value="${meal}">
                                    ${meal}
                                </option>
                            </c:forEach>

                        </select>

                    </div>

                    <div class="col-md-6">

                        <label class="form-label">
                            Meal Time
                        </label>

                        <input type="text"
                               name="mealTime"
                               maxlength="30"
                               class="form-control"
                               placeholder="08:00 AM"
                               required/>

                    </div>

                    <div class="col-12">

                        <label class="form-label">
                            Food Option 1
                        </label>

                        <input type="text"
                               name="option1"
                               maxlength="150"
                               class="form-control"
                               placeholder="Idly with sambar"
                               required/>

                    </div>

                    <div class="col-12">

                        <label class="form-label">
                            Food Option 2
                        </label>

                        <input type="text"
                               name="option2"
                               maxlength="150"
                               class="form-control"
                               placeholder="Vegetable upma"
                               required/>

                    </div>

                    <div class="col-12">

                        <label class="form-label">
                            Food Option 3
                        </label>

                        <input type="text"
                               name="option3"
                               maxlength="150"
                               class="form-control"
                               placeholder="Vegetable poha"
                               required/>

                    </div>

                </div>

                <button type="submit"
                        class="btn btn-primary mt-4">

                    Save Food Options

                </button>

            </form>

        </div>
    </div>

    <!-- CURRENT ACTIVE FOOD OPTIONS -->

    <div class="card border-0 shadow-sm">

        <div class="card-body">

            <h5>Current Food Options</h5>

            <div class="table-responsive">

                <table class="table table-hover">

                    <thead>
                        <tr>
                            <th>Meal Type</th>
                            <th>Meal Time</th>
                            <th>Food Name</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="food"
                                   items="${foodSchedule.foodItems}">

                            <c:if test="${food.active}">

                                <tr>

                                    <td>
                                        <c:out value="${food.mealType}"/>
                                    </td>

                                    <td>
                                        <c:out value="${food.mealTime}"/>
                                    </td>

                                    <td>
                                        <c:out value="${food.foodName}"/>
                                    </td>

                                </tr>

                            </c:if>

                        </c:forEach>

                    </tbody>

                </table>

            </div>

        </div>

    </div>

</div>
