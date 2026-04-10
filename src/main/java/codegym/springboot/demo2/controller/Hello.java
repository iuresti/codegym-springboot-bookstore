package codegym.springboot.demo2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;

@Controller
public class Hello {

    @GetMapping("/saludo")
    public String saludo(Model model) {


        model.addAttribute("name", "Adrián");

        model.addAttribute("items", Arrays.asList("Manzana", "Pera", "Limón"));

        return "hello";
    }
}
