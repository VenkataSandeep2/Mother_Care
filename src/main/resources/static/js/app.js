
document.addEventListener("DOMContentLoaded", function () 
	{
		console.log("MotherCare application loaded successfully!");
	});
	
	

function validateRegistrationForm() {

	    const fullName =
	        document.getElementById("fullName").value.trim();

	    const mobileNumber =
	        document.getElementById("mobileNumber").value.trim();

	    const email =
	        document.getElementById("email").value.trim();

	    const password =
	        document.getElementById("password").value;

	    const confirmPassword =
	        document.getElementById("confirmPassword").value;

	    const terms =
	        document.getElementById("terms").checked;

	    const message =
	        document.getElementById("registerMessage");

	    message.className = "mt-3";
	    message.textContent = "";

	    if (fullName.length < 2) {
	        message.classList.add("text-danger");
	        message.textContent = "Please enter your full name.";
	        return;
	    }

	    if (!/^[6-9][0-9]{9}$/.test(mobileNumber)) {
	        message.classList.add("text-danger");
	        message.textContent =
	            "Enter a valid 10-digit Indian mobile number.";
	        return;
	    }

	    if (email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
	        message.classList.add("text-danger");
	        message.textContent = "Enter a valid email address.";
	        return;
	    }

	    if (password.length < 8 || password.length > 72) {
	        message.classList.add("text-danger");
	        message.textContent =
	            "Password must contain between 8 and 72 characters.";
	        return;
	    }

	    if (password !== confirmPassword) {
	        message.classList.add("text-danger");
	        message.textContent = "Passwords do not match.";
	        return;
	    }

	    if (!terms) {
	        message.classList.add("text-danger");
	        message.textContent =
	            "Please accept the Terms & Conditions.";
	        return;
	    }

	    message.classList.add("text-success");
	    message.textContent =
	        "All registration fields are valid. Backend registration will be connected next.";
	}

	

	function toggleLoginPassword() {

	    const passwordField =
	        document.getElementById("loginPassword");

	    const toggleButton =
	        document.querySelector(".password-toggle");

	    if (!passwordField || !toggleButton) {
	        return;
	    }

	    if (passwordField.type === "password") {

	        passwordField.type = "text";
	        toggleButton.textContent = "Hide";

	    } else {

	        passwordField.type = "password";
	        toggleButton.textContent = "Show";

	    }
	}
