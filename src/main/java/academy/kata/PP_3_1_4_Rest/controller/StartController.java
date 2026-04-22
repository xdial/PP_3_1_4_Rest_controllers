package academy.kata.PP_3_1_4_Rest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class StartController {

    // Home page
    @GetMapping("/")
    public String index() {
        return "startPage";
    }
}
