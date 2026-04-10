package codegym.springboot.demo2.controller;

import codegym.springboot.demo2.dto.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FormController {

    @GetMapping("/form")
    public String index(Model model) {

        User user = new User();

        user.setName("Pablo");

        model.addAttribute("user", user);

        return "form";
    }

    @PostMapping("/form1")
    public String save(User user, Model model) {

        model.addAttribute("user", user);

        return "result";
    }

}
