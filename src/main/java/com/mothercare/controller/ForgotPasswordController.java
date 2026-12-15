
package com.mothercare.controller;

import java.time.Instant;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.dto.ForgotPasswordRequest;
import com.mothercare.dto.ResetPasswordRequest;
import com.mothercare.dto.VerifySecurityAnswerRequest;
import com.mothercare.service.PasswordResetService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ForgotPasswordController {

    private static final String RESET_MOBILE ="MC_RESET_MOBILE";

    private static final String RESET_USER_ID ="MC_RESET_USER_ID";

    private static final String RESET_VERIFIED_AT ="MC_RESET_VERIFIED_AT";

    private static final String RESET_ATTEMPTS ="MC_RESET_ATTEMPTS";

    private static final long RESET_VALIDITY_MILLIS =5 * 60 * 1000;

    private static final int MAX_ATTEMPTS = 5;

    private final PasswordResetService passwordResetService;

    public ForgotPasswordController(PasswordResetService passwordResetService) 
    {

        this.passwordResetService = passwordResetService;
    }

    // STEP 1: DISPLAY FORGOT PASSWORD PAGE

    @GetMapping("/forgot-password")
    public String showForgotPassword(Model model) 
    {

        model.addAttribute("pageTitle","MotherCare - Forgot Password");

        model.addAttribute("contentPage","../auth/forgot-password.jsp");

        model.addAttribute("forgotPasswordRequest",new ForgotPasswordRequest());

        return "common/layout";
    }

    // STEP 2: FIND SECURITY QUESTION

    @PostMapping("/forgot-password")
    public String findSecurityQuestion(
							            @Valid @ModelAttribute("forgotPasswordRequest")
							            ForgotPasswordRequest request,
							            BindingResult bindingResult,
							            Model model,
							            HttpSession session) 
    {

        if (bindingResult.hasErrors())
        {
        	model.addAttribute("pageTitle","MotherCare - Forgot Password");
            model.addAttribute("contentPage","/WEB-INF/views/auth/forgot-password.jsp");
            return "common/layout";
        }

        try {

            String question =passwordResetService.getSecurityQuestion(request.getMobileNumber());

            session.removeAttribute(RESET_USER_ID);
            session.removeAttribute(RESET_VERIFIED_AT);

            session.setAttribute(RESET_MOBILE,request.getMobileNumber().trim());

            session.setAttribute(RESET_ATTEMPTS, 0);

            model.addAttribute("securityQuestion",question);

            model.addAttribute("verifySecurityAnswerRequest",new VerifySecurityAnswerRequest());

            model.addAttribute("pageTitle","MotherCare - Verify Security Answer");

            	model.addAttribute("contentPage","/WEB-INF/views/auth/verify-security-answer.jsp");
            return "common/layout";

        } catch (IllegalArgumentException ex) {

            model.addAttribute("forgotPasswordError",ex.getMessage());

            model.addAttribute("pageTitle","MotherCare - Forgot Password");

            model.addAttribute("contentPage","../auth/forgot-password.jsp");

            return "common/layout";
        }
    }

    // STEP 3: VERIFY SECURITY ANSWER

    @PostMapping("/verify-security-answer")
    public String verifySecurityAnswer(
							            @Valid @ModelAttribute("verifySecurityAnswerRequest")
							            VerifySecurityAnswerRequest request,
							            BindingResult bindingResult,
							            HttpServletRequest servletRequest,
							            Model model,
							            RedirectAttributes redirectAttributes) 
    
    {

        HttpSession session = servletRequest.getSession(false);

        if (session == null || session.getAttribute(RESET_MOBILE) == null) 
        {
        	return "redirect:/forgot-password";
        }

        String mobileNumber =(String) session.getAttribute(RESET_MOBILE);

        String question;

        try {

            question =passwordResetService.getSecurityQuestion(mobileNumber);

        }
        catch (IllegalArgumentException ex) 
        {
        	session.removeAttribute(RESET_MOBILE);

            redirectAttributes.addFlashAttribute("forgotPasswordError","Recovery details are unavailable. Please start again.");

            return "redirect:/forgot-password";
        }

        if (bindingResult.hasErrors()) 
        {

            model.addAttribute("securityQuestion", question);

            model.addAttribute("pageTitle","MotherCare - Verify Security Answer");

            model.addAttribute("contentPage","/WEB-INF/views/auth/verify-security-answer.jsp");

            return "common/layout";
        }

        try {

            Long userId =passwordResetService.verifySecurityAnswer(mobileNumber,request.getAnswer());

            // Rotate the session ID after successful verification.
            servletRequest.changeSessionId();

            session.setAttribute(RESET_USER_ID, userId);

            session.setAttribute(RESET_VERIFIED_AT,Instant.now().toEpochMilli());

            session.removeAttribute(RESET_MOBILE);
            session.removeAttribute(RESET_ATTEMPTS);

            return "redirect:/reset-password";

        } catch (IllegalArgumentException ex) {

            Integer attempts =
                    (Integer) session.getAttribute(RESET_ATTEMPTS);

            attempts = (attempts == null) ? 1 : attempts + 1;

            session.setAttribute(RESET_ATTEMPTS, attempts);

            if (attempts >= MAX_ATTEMPTS) {

                session.removeAttribute(RESET_MOBILE);
                session.removeAttribute(RESET_ATTEMPTS);

                redirectAttributes.addFlashAttribute(
                    "forgotPasswordError",
                    "Too many incorrect attempts. Please start the recovery process again."
                );

                return "redirect:/forgot-password";
            }

            model.addAttribute(
                "securityQuestion",
                question
            );

            model.addAttribute(
                "verifyAnswerError",
                "Incorrect answer. Attempts remaining: "
                    + (MAX_ATTEMPTS - attempts)
            );

            model.addAttribute(
                "pageTitle",
                "MotherCare - Verify Security Answer"
            );

            model.addAttribute(
                "contentPage",
                "../auth/verify-security-answer.jsp"
            );

            return "common/layout";
        }
    }

    // STEP 4: DISPLAY RESET PASSWORD PAGE

    @GetMapping("/reset-password")
    public String showResetPassword(HttpSession session,Model model) {

        if (!isRecoveryAuthorized(session)) 
        {
            clearRecoverySession(session);
            return "redirect:/forgot-password";
        }

        model.addAttribute("resetPasswordRequest",new ResetPasswordRequest());

        model.addAttribute("pageTitle","MotherCare - Reset Password");

        model.addAttribute("contentPage","/WEB-INF/views/auth/reset-password.jsp");

        return "common/layout";
    }

    // STEP 5: SAVE NEW PASSWORD

    @PostMapping("/reset-password")
    public String resetPassword(
            @Valid @ModelAttribute("resetPasswordRequest")
            ResetPasswordRequest request,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (!isRecoveryAuthorized(session)) {
            clearRecoverySession(session);
            return "redirect:/forgot-password";
        }

        if (!request.getNewPassword().equals(
                request.getConfirmPassword())) {

            model.addAttribute(
                "resetPasswordError",
                "New password and confirm password do not match."
            );

            bindingResult.rejectValue(
                "confirmPassword",
                "password.mismatch",
                "Passwords do not match."
            );
        }

        if (bindingResult.hasErrors()) {

            model.addAttribute("pageTitle","MotherCare - Reset Password");

            model.addAttribute("contentPage","../auth/reset-password.jsp");

            return "common/layout";
        }

        try {

            Long userId =
                    (Long) session.getAttribute(RESET_USER_ID);

            passwordResetService.resetPassword(
                userId,
                request.getNewPassword()
            );

            clearRecoverySession(session);

            return "redirect:/login?resetSuccess";

        } catch (IllegalArgumentException ex) {

            model.addAttribute(
                "resetPasswordError",
                ex.getMessage()
            );

            model.addAttribute(
                "pageTitle",
                "MotherCare - Reset Password"
            );

            model.addAttribute(
                "contentPage",
                "../auth/reset-password.jsp"
            );

            return "common/layout";
        }
    }

    // CHECK SERVER-SIDE RECOVERY AUTHORIZATION

    private boolean isRecoveryAuthorized(HttpSession session) {

        if (session.getAttribute(RESET_USER_ID) == null
                || session.getAttribute(RESET_VERIFIED_AT) == null) {

            return false;
        }

        Long verifiedAt =
                (Long) session.getAttribute(RESET_VERIFIED_AT);

        return Instant.now().toEpochMilli() - verifiedAt
                <= RESET_VALIDITY_MILLIS;
    }

    // CLEAR RECOVERY DATA

    private void clearRecoverySession(HttpSession session) {

        session.removeAttribute(RESET_MOBILE);
        session.removeAttribute(RESET_USER_ID);
        session.removeAttribute(RESET_VERIFIED_AT);
        session.removeAttribute(RESET_ATTEMPTS);
    }
}
