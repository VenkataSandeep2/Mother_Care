
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<section class="container py-5">

    <div class="text-center mb-5">
        <h2 class="fw-bold">Welcome to MotherCare</h2>
        <p class="text-muted">
            Every journey is different. Choose the experience
            that best describes your current needs.
        </p>
    </div>

    <c:if test="${not empty onboardingError}">
        <div class="alert alert-danger">
            <c:out value="${onboardingError}"/>
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/onboarding"
          method="post">

        <input type="hidden"
               name="${_csrf.parameterName}"
               value="${_csrf.token}"/>

        <div class="row g-4">

            <div class="col-md-6 col-lg-3">
                <label class="w-100 h-100">
                    <input type="radio"
                           name="journeyType"
                           value="PLANNING"
                           class="d-none journey-option"
                           ${selectedJourney == 'PLANNING' ? 'checked' : ''}/>

                    <div class="card h-100 journey-card">
                        <div class="card-body text-center p-4">
                            <div class="display-3 mb-3">🤰</div>
                            <h5>Planning a Baby</h5>
                            <p class="text-muted small">
                                Prepare for pregnancy with
                                nutrition, lifestyle and
                                fertility-awareness education.
                            </p>
                        </div>
                    </div>
                </label>
            </div>

            <div class="col-md-6 col-lg-3">
                <label class="w-100 h-100">
                    <input type="radio"
                           name="journeyType"
                           value="PREGNANCY"
                           class="d-none journey-option"
                           ${selectedJourney == 'PREGNANCY' ? 'checked' : ''}/>

                    <div class="card h-100 journey-card">
                        <div class="card-body text-center p-4">
                            <div class="display-3 mb-3">🤱</div>
                            <h5>Pregnancy Care</h5>
                            <p class="text-muted small">
                                Follow pregnancy weeks,
                                nutrition, activities,
                                tests and mother care.
                            </p>
                        </div>
                    </div>
                </label>
            </div>

            <div class="col-md-6 col-lg-3">
                <label class="w-100 h-100">
                    <input type="radio"
                           name="journeyType"
                           value="BABY_CARE"
                           class="d-none journey-option"
                           ${selectedJourney == 'BABY_CARE' ? 'checked' : ''}/>

                    <div class="card h-100 journey-card">
                        <div class="card-body text-center p-4">
                            <div class="display-3 mb-3">👶</div>
                            <h5>Baby Care</h5>
                            <p class="text-muted small">
                                Explore baby growth,
                                milestones, vaccination
                                and age-based care.
                            </p>
                        </div>
                    </div>
                </label>
            </div>

            <div class="col-md-6 col-lg-3">
                <label class="w-100 h-100">
                    <input type="radio"
                           name="journeyType"
                           value="AWARENESS"
                           class="d-none journey-option"
                           ${selectedJourney == 'AWARENESS' ? 'checked' : ''}/>

                    <div class="card h-100 journey-card">
                        <div class="card-body text-center p-4">
                            <div class="display-3 mb-3">📚</div>
                            <h5>Awareness</h5>
                            <p class="text-muted small">
                                Learn about women's health,
                                pregnancy, nutrition
                                and baby care.
                            </p>
                        </div>
                    </div>
                </label>
            </div>

        </div>

        <div class="text-center mt-5">
            <button type="submit"
                    class="btn btn-success btn-lg px-5"
                    id="continueButton"
                    disabled>
                Continue
            </button>
        </div>

    </form>
</section>

<style>
    .journey-card {
        cursor: pointer;
        border: 2px solid #e5e7eb;
        border-radius: 14px;
        transition: all 0.2s ease;
    }

    .journey-card:hover {
        border-color: #198754;
        transform: translateY(-4px);
    }

    .journey-option:checked + .journey-card {
        border-color: #198754;
        background-color: #effaf3;
        box-shadow: 0 0 0 2px rgba(25, 135, 84, 0.12);
    }
</style>

<script>
    document.addEventListener("DOMContentLoaded", function () {

        const options = document.querySelectorAll(".journey-option");
        const continueButton = document.getElementById("continueButton");

        function updateSelection() {
            const selected = document.querySelector(
                'input[name="journeyType"]:checked'
            );

            continueButton.disabled = !selected;
        }

        options.forEach(function (option) {
            option.addEventListener("change", updateSelection);
        });

        updateSelection();
    });
</script>
