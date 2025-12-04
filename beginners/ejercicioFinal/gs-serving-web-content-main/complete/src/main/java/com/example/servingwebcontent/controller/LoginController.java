package com.example.servingwebcontent.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String login() {
        return "login"; // login.html
    }

    @PostMapping("/login")
    public String doLogin(String user, String pass, HttpSession session) {

        // LOGIN MANUAL DEL EJERCICIO 29
        if (user.equals("pepe") && pass.equals("password")) {

            session.setAttribute("usuario", user);
            return "redirect:/inicio"; // página principal del proyecto
        }

        return "redirect:/login?error";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

}
