
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="container-fluid mc-profile-page">

    <%-- PAGE HEADER --%>

    <div class="mc-profile-heading">

        <div>
            <span class="mc-profile-eyebrow">
                MOTHERCARE ACCOUNT
            </span>

            <h2>My Profile</h2>

            <p>
                View and manage your personal account information.
            </p>
        </div>

        <div class="mc-profile-avatar">
            <span>👤</span>
        </div>

    </div>


    <%-- SUCCESS MESSAGE --%>

  
			<c:if test="${not empty successMessage}">
			
			    <script>
			        window.addEventListener("load", function () {
			            alert("Your profile has been updated successfully!");
			        });
			    </script>
			
			</c:if>



    <%-- ERROR MESSAGE --%>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger" role="alert">
            <c:out value="${errorMessage}"/>
        </div>
    </c:if>


    <%-- PROFILE FORM --%>

    <div class="card mc-profile-card">

        <div class="card-body p-4">

            <div class="mc-profile-card-heading">

                <div>
                    <h5>Personal Information</h5>

                    <p>
                        Update your personal details below.
                    </p>
                </div>

                <span class="mc-profile-section-icon">
                    ✎
                </span>

            </div>


           <form:form
           method="post"
		    action="${pageContext.request.contextPath}/profile"
		    modelAttribute="profileUpdateRequest"
		    cssClass="mc-profile-form">
                <%-- CSRF SECURITY --%>

                <input type="hidden"
                       name="${_csrf.parameterName}"
                       value="${_csrf.token}"/>


                <div class="row g-4">

                    <%-- USER ID --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            User ID
                        </label>

                        <input type="text"
                               class="form-control"
                               value="${profileUser.userId}"
                               readonly>

                        <small class="text-muted">
                            Your account identification number.
                        </small>

                    </div>


                    <%-- MOBILE NUMBER --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            Mobile Number
                        </label>

                        <input type="text"
                               class="form-control"
                               value="${profileUser.mobileNumber}"
                               readonly>

                        <small class="text-muted">
                            Your mobile number is used for login.
                        </small>

                    </div>


                    <%-- FULL NAME --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            Full Name <span class="text-danger">*</span>
                        </label>

                        <form:input
                            path="fullName"
                            cssClass="form-control"
                            placeholder="Enter your full name"
                            maxlength="100"/>

                        <form:errors
                            path="fullName"
                            cssClass="text-danger small"/>

                    </div>


                    <%-- EMAIL --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            Email Address
                        </label>

                        <form:input
                            path="email"
                            type="email"
                            cssClass="form-control"
                            placeholder="Enter your email address"
                            maxlength="150"/>

                        <form:errors
                            path="email"
                            cssClass="text-danger small"/>

                    </div>


                    <%-- AGE --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            Age
                        </label>

                        <form:input
                            path="age"
                            type="number"
                            min="13"
                            max="100"
                            cssClass="form-control"
                            placeholder="Enter your age"/>

                        <form:errors
                            path="age"
                            cssClass="text-danger small"/>

                    </div>


                    <%-- GENDER --%>

                    <div class="col-md-6">

                        <label class="form-label">
                            Gender
                        </label>

                        <form:select
                            path="gender"
                            cssClass="form-select">

                            <form:option value="">
                                Select gender
                            </form:option>

                            <form:option value="Female">
                                Female
                            </form:option>

                            <form:option value="Male">
                                Male
                            </form:option>

                            <form:option value="Other">
                                Other
                            </form:option>

                            <form:option value="Prefer not to say">
                                Prefer not to say
                            </form:option>

                        </form:select>

                        <form:errors
                            path="gender"
                            cssClass="text-danger small"/>

                    </div>
                    
                    <%-- ACCOUNT RECOVERY DETAILS --%>

<div class="col-12">
    <hr>

    <h5 class="mt-2">Account Recovery</h5>

    <p class="text-muted">
        Set a security question and answer to recover your password
        if you forget it.
    </p>

    <c:if test="${securityQuestionConfigured}">
        <div class="alert alert-success">
            Your security question is already configured.
            Leave the answer blank to keep your existing answer.
        </div>
    </c:if>
</div>

<div class="col-md-6">

    <label class="form-label">
        Security Question
    </label>

    <form:select path="securityQuestion" cssClass="form-select">

        <form:option value="">Select a security question</form:option>

        <form:option value="What is the name of your first school?">
            What is the name of your first school?
        </form:option>

        <form:option value="What is your childhood nickname?">
            What is your childhood nickname?
        </form:option>

        <form:option value="In which city were you born?">
            In which city were you born?
        </form:option>

        <form:option value="What is the name of your favourite teacher?">
            What is the name of your favourite teacher?
        </form:option>

        <form:option value="What was the name of your first pet?">
            What was the name of your first pet?
        </form:option>

    </form:select>

    <form:errors path="securityQuestion"
                 cssClass="text-danger small"/>

</div>

<div class="col-md-6">

    <label class="form-label">
        Security Answer
    </label>

    <form:password
        path="securityAnswer"
        cssClass="form-control"
        placeholder="Enter your security answer"
        maxlength="100"
        autocomplete="off"/>

    <form:errors path="securityAnswer"
                 cssClass="text-danger small"/>

    <small class="text-muted">
        Enter an answer you can remember.
        Your saved answer is never displayed.
    </small>

</div>

                </div>


                <%-- BUTTONS --%>
					<div class="mc-profile-actions" id="profileActions"			     style="display: none;">
				
				    <button type="reset" class="btn mc-profile-cancel-btn">
				        Cancel
				    </button>
				
				    <button type="submit" class="btn mc-profile-save-btn">
				        Save Changes
				    </button>
				
				</div>


            </form:form>

<script>
document.addEventListener("DOMContentLoaded", function () {

    const profileForm = document.querySelector(".mc-profile-form");
    const profileActions = document.getElementById("profileActions");

    if (!profileForm || !profileActions) {
        return;
    }

    // Get all editable form fields
    const fields = profileForm.querySelectorAll(
        "input:not([type='hidden']):not([type='submit']):not([type='reset']), select, textarea"
    );

    // Store the original values
    const originalValues = Array.from(fields).map(function (field) {
        return field.value;
    });

    // Check whether any field has changed
    function checkProfileChanges() {

        let hasChanges = false;

        fields.forEach(function (field, index) {

            if (field.value !== originalValues[index]) {
                hasChanges = true;
            }

        });

        // Show buttons only when changes exist
        profileActions.style.display = hasChanges ? "flex" : "none";
    }

    // Detect typing and selection changes
    fields.forEach(function (field) {

        field.addEventListener("input", checkProfileChanges);
        field.addEventListener("change", checkProfileChanges);

    });

    // Cancel button resets fields to their original values
    profileForm.addEventListener("reset", function () {

        setTimeout(function () {
            checkProfileChanges();
        }, 0);

    });

});
</script>

        </div>

    </div>


    <%-- PREGNANCY INFORMATION CARD --%>

    <div class="mc-pregnancy-profile-link">

        <div class="mc-pregnancy-profile-icon">
            ♡
        </div>

        <div class="flex-grow-1">

            <h5>Pregnancy Information</h5>

            <p>
                Manage your pregnancy dates, LMP information
                and pregnancy history separately.
            </p>

            <a href="${pageContext.request.contextPath}/pregnancy-profile">
                Manage Pregnancy Profile →
            </a>

        </div>

    </div>


    <%-- ACCOUNT SECURITY NOTE --%>

    <div class="mc-profile-security-note">

        <strong>Account Security</strong>

        <p>
            Your password and login mobile number are not
            changed through this form. Keep your login
            credentials secure.
        </p>

    </div>

</div>
