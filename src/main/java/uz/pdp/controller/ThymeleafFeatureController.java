package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dto.UserCreator;

@Controller
public class ThymeleafFeatureController {
    @GetMapping("/text")
    public ModelAndView text() {
        ModelAndView modelAndView = new ModelAndView("text");
        modelAndView.addObject("user", "Ali Aliyev");
        return modelAndView;
    }

    @GetMapping("/se")
    public ModelAndView se() {
        ModelAndView  modelAndView = new ModelAndView("se");
        modelAndView.addObject("fullName", "Ali Aliyev");
        modelAndView.addObject("user", new UserCreator( 1, "Yunusov", "Salohiddin", 22));
        return modelAndView;
    }

    @GetMapping("/literals")
    public ModelAndView literals() {
        ModelAndView  modelAndView = new ModelAndView("literals");
        modelAndView.addObject("fullName", "Ali Aliyev");
        modelAndView.addObject("user", new UserCreator( 1, "Yunusov", "Salohiddin", 22));
        return modelAndView;
    }

    @GetMapping("/arifmetik_operations")
    public ModelAndView arifmetik_operations() {
        ModelAndView  modelAndView = new ModelAndView("arifmetik_operations");
        modelAndView.addObject("fullName", "Ali Aliyev");
        modelAndView.addObject("user", new UserCreator( 1, "Yunusov", "Salohiddin", 22));
        return modelAndView;
    }

    @GetMapping("/comparators")
    public ModelAndView comparators() {
        ModelAndView  modelAndView = new ModelAndView("comparators");
        modelAndView.addObject("fullName", "Ali Aliyev");
        modelAndView.addObject("user", new UserCreator( 1, "Yunusov", "Salohiddin", 22));
        return modelAndView;
    }
}
