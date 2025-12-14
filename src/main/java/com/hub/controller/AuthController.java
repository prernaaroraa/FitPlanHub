package com.hub.controller;


import com.hub.pojo.Role;
import com.hub.pojo.User;
import com.hub.dao.UserDao;
import com.hub.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired private AuthService authService;
    @Autowired private UserDao userDao;

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {
        User u = authService.findUserByEmail(email);
        if (u == null || !authService.verify(password, u.getPassword())) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
        model.addAttribute("user", u);
        return "redirect:/";
    }

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String email, Model model) {
        boolean ok = authService.sendLoginOtp(email);
        model.addAttribute("otpSent", ok);
        return "login";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp,
                            Model model) {
        if (!authService.verifyOtp(email, otp)) {
            model.addAttribute("error", "Invalid OTP");
            return "login";
        }
        User u = authService.findUserByEmail(email);
        if (u == null) {
            model.addAttribute("error", "User not found");
            return "login";
        }
        model.addAttribute("user", u);
        return "redirect:/";
    }

    @GetMapping("/signup")
    public String signupPage() { return "signup"; }

    @PostMapping("/signup")
    public String signup(@RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password,
                         @RequestParam String role,
                         Model model) {
        if (authService.findUserByEmail(email) != null) {
            model.addAttribute("error", "Email already registered");
            return "signup";
        }
        User u = new User();
        u.setName(name); u.setEmail(email);
        u.setPassword(authService.hash(password));
        u.setRole(Role.valueOf(role));
        Long id = userDao.create(u);
        if (id <= 0) {
            model.addAttribute("error", "Signup failed");
            return "signup";
        }
        return "redirect:/login";
    }
}