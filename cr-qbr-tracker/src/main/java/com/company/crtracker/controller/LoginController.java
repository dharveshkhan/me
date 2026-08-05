package com.company.crtracker.controller;

import com.company.crtracker.model.ChangeRequest;
import com.company.crtracker.model.CrSearchCriteria;
import com.company.crtracker.model.User;
import com.company.crtracker.service.AuthService;
import com.company.crtracker.service.ChangeRequestService;
import com.company.crtracker.util.AppConstants;
import com.company.crtracker.util.DateUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute(AppConstants.SESSION_USER) != null) {
            return "redirect:/dashboard";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Optional<User> user = authService.authenticate(username, password);
        if (user.isPresent()) {
            session.setAttribute(AppConstants.SESSION_USER, user.get());
            return "redirect:/dashboard";
        }
        redirectAttributes.addFlashAttribute("error", "Invalid username or password");
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
