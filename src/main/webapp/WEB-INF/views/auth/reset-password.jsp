
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">

            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4 p-md-5">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold">Create New Password</h2>
                        <p class="text-muted">
                            Enter your new password below.
                        </p>
                    </div>

                    <c:if test="${not empty resetPasswordError}">
                        <div class="alert alert-danger">
                            <c:out value="${resetPasswordError}"/>
                        </div>
                    </c:if>

                    <form:form
                        method="post"
                        action="${pageContext.request.contextPath}/reset-password"
                        modelAttribute="resetPasswordRequest">

                        <input type="hidden"
                               name="${_csrf.parameterName}"
                               value="${_csrf.token}"/>

                        <div class="mb-3">
                            <label class="form-label">
                                New Password
                            </label>

                            <form:password
                                path="newPassword"
                                cssClass="form-control"
                                placeholder="Enter new password"
                                minlength="8"
                                maxlength="72"
                                autocomplete="new-password"
                                required="required"/>

                            <form:errors
                                path="newPassword"
                                cssClass="text-danger small"/>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">
                                Confirm New Password
                            </label>

                            <form:password
                                path="confirmPassword"
                                cssClass="form-control"
                                placeholder="Confirm new password"
                                maxlength="72"
                                autocomplete="new-password"
                                required="required"/>

                            <form:errors
                                path="confirmPassword"
                                cssClass="text-danger small"/>
                        </div>

                        <small class="text-muted d-block mb-3">
                            Password must contain 8 to 72 characters.
                        </small>

                        <button type="submit"
                                class="btn btn-primary w-100 py-2">
                            Change Password
                        </button>

                    </form:form>

                </div>
            </div>

        </div>
    </div>
</div>
