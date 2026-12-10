package com.example.shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Value("${app.user}")
    private String user;

    @Value("${app.password}")
    private String password;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    // Demo check only. Use Spring Security for a real application.
    @PostMapping("/login")
    public String login(@RequestParam String userId,
                        @RequestParam("password") String entered,
                        Model model) {
        if (user.equals(userId) && password.equals(entered)) {
            model.addAttribute("userId", userId);
            return "welcome";
        }
        model.addAttribute("error", "User id or password is wrong. Try again.");
        return "login";
    }
}
