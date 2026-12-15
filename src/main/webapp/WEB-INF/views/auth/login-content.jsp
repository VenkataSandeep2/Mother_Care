
<div class="login-wrapper">

    <!-- LEFT SIDE: LOGIN FORM -->
    <div class="login-panel">

        <div class="login-heading">

            <span class="login-tag">
                WELCOME BACK TO MOTHERCARE
            </span>

            <h2>Welcome Back!</h2>

            <p>
                Continue your beautiful journey with us.
            </p>

        </div>

        <form action="${pageContext.request.contextPath}/login"
              method="post"
              id="loginForm">

            <!-- Spring Security CSRF token -->
            <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">

            <div class="form-group-mc">

                <label for="username">
                    Mobile Number <span>*</span>
                </label>

                <input type="tel"
                       id="username"
                       name="username"
                       placeholder="Enter your 10-digit mobile number"
                       maxlength="10"
                       pattern="[6-9][0-9]{9}"
                       autocomplete="username"
                       required>

            </div>

            <div class="form-group-mc">

                <label for="loginPassword">
                    Password <span>*</span>
                </label>

                <div class="password-input-wrapper">

                    <input type="password"
                           id="loginPassword"
                           name="password"
                           placeholder="Enter your password"
                           autocomplete="current-password"
                           required>

                    <button type="button"
                            class="password-toggle"
                            onclick="toggleLoginPassword()">
                        Show
                    </button>

                </div>

            </div>

            <div class="login-options">

                <label class="remember-option">
                    <input type="checkbox"
                           name="remember-me">
                    Remember Me
                </label>

                <a href="${pageContext.request.contextPath}/forgot-password">
                    Forgot Password?
                </a>

            </div>

            <button type="submit"
                    class="login-button">
                Log In
            </button>

            <div class="login-divider">
                <span>OR</span>
            </div>

            <p class="create-account-link">
                Don't have an account?
                <a href="${pageContext.request.contextPath}/register">
                    Create Account
                </a>
            </p>
            
            <c:if test="${not empty successMessage}">
			    <div class="alert alert-success">
			        <c:out value="${successMessage}" />
			    </div>
			</c:if>
			
			<c:if test="${not empty loginError}">
			    <div class="alert alert-danger">
			        <c:out value="${loginError}" />
			    </div>
			</c:if>

        </form>

    </div>


    <!-- RIGHT SIDE: BABY IMAGE SHOWCASE -->
    <div class="login-showcase">

        <div class="login-showcase-overlay">

            <span>LOVE • CARE • HAPPINESS</span>

            <h2>
                Every Little Step<br>
                Matters.
            </h2>

            <p>
                Your trusted companion from pregnancy
                to your baby's growing years.
            </p>

        </div>

        <div class="login-baby-marquee">

            <!-- First image group -->
            <div class="login-baby-track">

                <img src="${pageContext.request.contextPath}/images/baby-1.jpg"
                     alt="Smiling baby">

                <img src="${pageContext.request.contextPath}/images/baby-2.jpg"
                     alt="Sleeping newborn">

                <img src="${pageContext.request.contextPath}/images/baby-3.jpg"
                     alt="Happy baby">

                <img src="${pageContext.request.contextPath}/images/baby-4.jpg"
                     alt="Baby portrait">

            </div>

            <!-- Duplicate group for continuous scrolling -->
            <div class="login-baby-track" aria-hidden="true">

                <img src="${pageContext.request.contextPath}/images/baby-1.jpg" alt="">
                <img src="${pageContext.request.contextPath}/images/baby-2.jpg" alt="">
                <img src="${pageContext.request.contextPath}/images/baby-3.jpg" alt="">
                <br>
                <img src="${pageContext.request.contextPath}/images/baby-4.jpg" alt="">
				<img src="${pageContext.request.contextPath}/images/baby-2.jpg" alt="">
                <img src="${pageContext.request.contextPath}/images/baby-3.jpg" alt="">
            </div>

        </div>

    </div>

</div>
