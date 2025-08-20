package com.techacademy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Locale;

@Controller
public class OutputController {

    @Autowired
    private MessageSource messageSource;

    @PostMapping("/output")
    public String postOutput(@RequestParam("userInput") String userInput, Model model, Locale locale) {
        model.addAttribute("userInput", userInput);
        model.addAttribute("titleMessage", messageSource.getMessage("output.title", null, locale));
        model.addAttribute("infoMessage", messageSource.getMessage("output.message", null, locale));
        return "output";
    }
}