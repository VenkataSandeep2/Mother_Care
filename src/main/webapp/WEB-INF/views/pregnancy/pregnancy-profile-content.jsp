
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="container-fluid py-4">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h2 class="fw-bold">Pregnancy Profile</h2>
            <p class="text-muted mb-0">
                Add and manage your pregnancy information.
            </p>
        </div>
    </div>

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

    <div class="card border-0 shadow-sm mb-4">
        <div class="card-body p-4">

            <h5 class="fw-bold mb-3">Pregnancy Details</h5>

            <form:form method="post"
                       action="${pageContext.request.contextPath}/pregnancy-profile"
                       modelAttribute="pregnancyProfileRequest">

                <input type="hidden"
                       name="${_csrf.parameterName}"
                       value="${_csrf.token}"/>

                <div class="mb-4">
                    <label class="form-label fw-semibold">
                        How was your due date determined?
                    </label>

                    <div class="row g-3">

                        <div class="col-md-4">
                            <div class="form-check border rounded p-3">
                                <form:radiobutton path="dueDateSource"
                                                  value="LMP"
                                                  id="sourceLmp"
                                                  cssClass="form-check-input"/>
                                <label class="form-check-label fw-semibold"
                                       for="sourceLmp">
                                    Last Menstrual Period (LMP)
                                </label>
                            </div>
                        </div>

                        <div class="col-md-4">
                            <div class="form-check border rounded p-3">
                                <form:radiobutton path="dueDateSource"
                                                  value="ULTRASOUND"
                                                  id="sourceUltrasound"
                                                  cssClass="form-check-input"/>
                                <label class="form-check-label fw-semibold"
                                       for="sourceUltrasound">
                                    Ultrasound
                                </label>
                            </div>
                        </div>

                        <div class="col-md-4">
                            <div class="form-check border rounded p-3">
                                <form:radiobutton path="dueDateSource"
                                                  value="DOCTOR"
                                                  id="sourceDoctor"
                                                  cssClass="form-check-input"/>
                                <label class="form-check-label fw-semibold"
                                       for="sourceDoctor">
                                    Doctor's Assessment
                                </label>
                            </div>
                        </div>

                    </div>
                    <form:errors path="dueDateSource"
                                 cssClass="text-danger small"/>
                </div>

                <div class="row g-3">

                    <div class="col-md-6" id="lmpSection">
                        <label class="form-label fw-semibold">
                            Last Menstrual Period Date
                        </label>

                        <form:input path="lmpDate"
                                    type="date"
                                    id="lmpDate"
                                    cssClass="form-control"/>

                        <form:errors path="lmpDate"
                                     cssClass="text-danger small"/>
                    </div>

                    <div class="col-md-6" id="eddSection">
                        <label class="form-label fw-semibold">
                            Expected Due Date
                        </label>

                        <form:input path="expectedDueDate"
                                    type="date"
                                    id="expectedDueDate"
                                    cssClass="form-control"/>

                        <form:errors path="expectedDueDate"
                                     cssClass="text-danger small"/>
                    </div>

                </div>

                <div class="alert alert-info mt-4">
                    <strong>Note:</strong>
                    Pregnancy dates are estimates. Your healthcare
                    professional's assessment should take priority.
                </div>

                <div class="d-flex justify-content-end mt-3">
                    <button type="submit" class="btn btn-primary px-4">
                        Save Pregnancy Profile
                    </button>
                </div>

            </form:form>
			
<!-- ==========================================
     PREGNANCY COMPLETION SECTION
========================================== -->

<c:forEach var="activeProfile"
           items="${pregnancyProfiles}">

    <c:if test="${activeProfile.pregnancyStatus eq 'ACTIVE'}">

        <section class="mc-delivery-card">

            <span class="mc-delivery-eyebrow">
                PREGNANCY JOURNEY
            </span>

            <h4>Pregnancy Status Update</h4>

            <div class="mc-delivery-info">

                <div>
                    <small>Pregnancy Status</small>

                    <strong class="mc-status-active">
                        Active
                    </strong>
                </div>

                <div>
                    <small>Expected Delivery Date</small>

                    <strong>
                        <c:out value="${activeProfile.expectedDueDate}"/>
                    </strong>
                </div>

            </div>

            <div class="mc-delivery-wishes">

                <h5>Wishing You a Safe Delivery</h5>

                <p>
                    Wishing you and your baby good health,
                    happiness and a safe delivery.
                </p>

            </div>

            <h5>Has your baby arrived?</h5>

            <p>
                Confirm delivery only after your baby
                has been delivered.
            </p>

            <form method="post"
                  action="${pageContext.request.contextPath}/pregnancy-profile/confirm-delivery"
                  onsubmit="return confirm('Confirm the actual delivery date and complete this pregnancy profile?');">

                <input type="hidden"
                       name="${_csrf.parameterName}"
                       value="${_csrf.token}"/>

                <input type="hidden"
                       name="pregnancyId"
                       value="${activeProfile.pregnancyId}"/>

                <div class="mb-3">

                    <label class="form-label">
                        Actual Delivery Date
                    </label>

                    <input type="date"
                           name="actualDeliveryDate"
                           class="form-control"
                           max="${today}"
                           required/>

                </div>

                <button type="submit"
                        class="mc-delivery-button">

                    Confirm Delivery

                </button>

            </form>

            <p class="mc-delivery-note">

                If you are still pregnant, no action
                is required. Your pregnancy profile
                will remain active.

		            </p>
		
		        </section>
		
		    </c:if>
		
		</c:forEach>
			
        </div>
    </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <h5 class="fw-bold mb-3">Pregnancy History</h5>

            <c:choose>
                <c:when test="${not empty pregnancyProfiles}">

                    <div class="table-responsive">
                        <table class="table table-bordered align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>Pregnancy ID</th>
                                    <th>LMP Date</th>
                                    <th>Expected Due Date</th>
                                    <th>Date Source</th>
                                    <th>Status</th>
                                    <th>Actual Delivery Date</th>
									<th>Pregnancy Outcome</th>
                                </tr>
                            </thead>

                            <tbody>
                                <c:forEach var="profile"
                                           items="${pregnancyProfiles}">
                                    <tr>
                                        <td>${profile.pregnancyId}</td>
                                        <td>${profile.lmpDate}</td>
                                        <td>${profile.expectedDueDate}</td>
                                        <td>${profile.dueDateSource}</td>
                                       
<td>

    <c:choose>

        <c:when test="${profile.pregnancyStatus eq 'ACTIVE'}">

            <span class="mc-status-active">
                Active
            </span>

        </c:when>

        <c:otherwise>

            <span class="mc-status-inactive">
                Inactive
            </span>

        </c:otherwise>

    </c:choose>

</td>

<td>

    <c:out value="${profile.actualDeliveryDate}"
           default="-"/>

</td>

<td>

    <c:choose>

        <c:when test="${profile.pregnancyOutcome eq 'DELIVERED'}">

            <span class="mc-status-delivered">
                Delivered
            </span>

        </c:when>

        <c:otherwise>

            <c:out value="${profile.pregnancyOutcome}"
                   default="-"/>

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
                    <p class="text-muted mb-0">
                        No pregnancy profile has been added yet.
                    </p>
                </c:otherwise>
            </c:choose>

        </div>
    </div>

</div>

<script>
document.addEventListener("DOMContentLoaded", function () {

    const sourceOptions =
        document.querySelectorAll('input[name="dueDateSource"]');

    const lmpSection = document.getElementById("lmpSection");
    const eddSection = document.getElementById("eddSection");

    function updateDateFields() {

        const selected = document.querySelector(
            'input[name="dueDateSource"]:checked'
        );

        const source = selected ? selected.value : "";

        lmpSection.style.display =
            source === "LMP" ? "block" : "none";

        eddSection.style.display =
            source === "LMP" ? "none" : "block";
    }

    sourceOptions.forEach(function (option) {
        option.addEventListener("change", updateDateFields);
    });

    updateDateFields();
});
</script>