
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">

            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4 p-md-5">

                    <div class="text-center mb-4">
                        <h2 class="fw-bold">Verify Your Identity</h2>
                        <p class="text-muted">
                            Answer your saved security question
                            to continue.
                        </p>
                    </div>

                    <c:if test="${not empty verifyAnswerError}">
                        <div class="alert alert-danger">
                            <c:out value="${verifyAnswerError}"/>
                        </div>
                    </c:if>

                    <form:form
                        method="post"
                        action="${pageContext.request.contextPath}/verify-security-answer"
                        modelAttribute="verifySecurityAnswerRequest">

                        <input type="hidden"
                               name="${_csrf.parameterName}"
                               value="${_csrf.token}"/>

                        <div class="mb-3">
                            <label class="form-label">
                                Your Security Question
                            </label>

                            <div class="form-control bg-light">
                                <c:out value="${securityQuestion}"/>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">
                                Your Answer
                            </label>

                            <form:input
                                path="answer"
                                cssClass="form-control"
                                placeholder="Enter your answer"
                                autocomplete="off"
                                maxlength="100"
                                required="required"/>

                            <form:errors
                                path="answer"
                                cssClass="text-danger small"/>
                        </div>

                        <button type="submit"
                                class="btn btn-primary w-100 py-2">
                            Verify Answer
                        </button>

                    </form:form>

                    <div class="text-center mt-4">
                        <a href="${pageContext.request.contextPath}/forgot-password">
                            Start Again
                        </a>
                    </div>

                </div>
            </div>

        </div>
    </div>
</div>
