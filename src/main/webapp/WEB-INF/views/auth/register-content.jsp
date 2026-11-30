
<div class="registration-wrapper">

    <!-- LEFT SIDE: REGISTRATION FORM -->
    <div class="registration-panel">

        <div class="registration-heading">
            <span class="registration-tag">WELCOME TO MOTHERCARE</span>
            <h2>Create Your Account</h2>
            <p>Every beautiful journey deserves a little care.</p>
        </div>

      <form id="registrationForm"
      action="${pageContext.request.contextPath}/register"
      method="post">

    <input type="hidden"
           name="${_csrf.parameterName}"
           value="${_csrf.token}">
           
            <div class="form-group-mc">
                <label>Full Name <span>*</span></label>
                <input type="text" id="fullName"
                       name="fullName"
                       placeholder="Enter your full name"
                       required>
            </div>

            <div class="form-group-mc">
                <label>Mobile Number <span>*</span></label>
                <input type="tel" id="mobileNumber"
                       name="mobileNumber"
                       placeholder="Enter 10-digit mobile number"
                       maxlength="10"
                       pattern="[6-9][0-9]{9}"
                       required>
            </div>

            <div class="form-group-mc">
                <label>Email Address</label>
                <input type="email" id="email"
                       name="email"
                       placeholder="Enter your email address">
            </div>

            <div class="form-group-mc">
                <label>Password <span>*</span></label>
                <input type="password" id="password"
                       name="password"
                       placeholder="Create your password"
                       minlength="8"
                       required>
            </div>

            <div class="form-group-mc">
                <label>Confirm Password <span>*</span></label>
                <input type="password" id="confirmPassword"
                       name="confirmPassword"
                       placeholder="Confirm your password"
                       required>
            </div>

            <div class="registration-terms">
                <<input type="checkbox"id="terms"name="termsAccepted" value="true"required>
                <label for="terms">
                    I agree to the Terms and Conditions.
                </label>
            </div>

            <button type="submit" class="register-button">
                Create My Account
            </button>

            <p class="login-link">
                Already have an account?
                <a href="/login">Sign In</a>
            </p>

        </form>

    </div>

    <!-- RIGHT SIDE: BABY IMAGE MARQUEE -->
    <div class="baby-showcase">

        <div class="baby-showcase-overlay">
            <span>LOVE • CARE • GROWTH</span>
            <h2>Little Moments,<br>Beautiful Memories.</h2>
            <p>
                Supporting mothers and celebrating
                every little milestone.
            </p>
        </div>

        <div class="baby-marquee">

            <div class="baby-track">

                <img src="/images/baby-1.jpg" alt="Happy baby">
                <img src="/images/baby-2.jpg" alt="Newborn baby">
                <img src="/images/baby-3.jpg" alt="Baby smiling">

                <img src="/images/baby-4.jpg" alt="Baby sleeping">
                <img src="/images/baby-5.jpg" alt="Baby playing">
                <img src="/images/baby-6.jpg" alt="Baby portrait">

            </div>

            <!-- Duplicate images for continuous animation -->
            <div class="baby-track" aria-hidden="true">

                <img src="/images/baby-1.jpg" alt="">
                <img src="/images/baby-2.jpg" alt="">
                <img src="/images/baby-3.jpg" alt="">

                <img src="/images/baby-4.jpg" alt="">
                <img src="/images/baby-5.jpg" alt="">
                <img src="/images/baby-6.jpg" alt="">

            </div>

        </div>

    </div>

</div>
