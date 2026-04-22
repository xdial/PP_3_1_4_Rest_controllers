package academy.kata.PP_3_1_4_Rest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/registration")
    public String showRegistrationForm() {
        return "registration";
    }

    @GetMapping("/admin")
    public String showAdminPage() {
        return "bsadmin";
    }

    @GetMapping("/user")
    public String showUserPage() {
        return "bsuser";
    }
}