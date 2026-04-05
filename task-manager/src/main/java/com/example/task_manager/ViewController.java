package com.example.task_manager;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/login")
    public String login() {
        return "login"; // Looks for login.html
    }

    @GetMapping("/signup")
    public String signup() {
        return "signup"; // Looks for signup.html
    }

    @GetMapping("/")
    public String index() {
        return "index"; // Looks for index.html (your dashboard)
    }
}