
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">

            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4 p-md-5">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold">Forgot Password?</h2>
                        <p class="text-muted">
                            Enter your registered mobile number
                            to recover your account.
                        </p>
                    </div>

                    <c:if test="${not empty forgotPasswordError}">
                        <div class="alert alert-danger">
                            <c:out value="${forgotPasswordError}"/>
                        </div>
                    </c:if>

                    <form:form
                        method="post"
                        action="${pageContext.request.contextPath}/forgot-password"
                        modelAttribute="forgotPasswordRequest">

                        <input type="hidden"
                               name="${_csrf.parameterName}"
                               value="${_csrf.token}"/>

                        <div class="mb-3">
                            <label class="form-label">
                                Registered Mobile Number
                            </label>

                            <form:input
                                path="mobileNumber"
                                type="tel"
                                cssClass="form-control"
                                placeholder="Enter 10-digit mobile number"
                                maxlength="10"
                                required="required"/>

                            <form:errors
                                path="mobileNumber"
                                cssClass="text-danger small"/>
                        </div>

                        <button type="submit"
                                class="btn btn-primary w-100 py-2">
                            Continue
                        </button>

                    </form:form>

                    <div class="text-center mt-4">
                        <a href="${pageContext.request.contextPath}/login">
                            Back to Login
                        </a>
                    </div>

                </div>
            </div>

        </div>
    </div>
</div>
