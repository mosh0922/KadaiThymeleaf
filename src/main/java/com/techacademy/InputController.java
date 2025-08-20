package com.techacademy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Locale;

@Controller
public class InputController {

    @Autowired
    private MessageSource messageSource;

    @GetMapping("/input")
    public String getInput(@RequestParam(name = "previous", required = false) String previous,
                           Model model, Locale locale) {

        // メッセージを取得してモデルにセット
        model.addAttribute("titleMessage", messageSource.getMessage("input.title", null, locale));
        model.addAttribute("labelMessage", messageSource.getMessage("input.label", null, locale));
        model.addAttribute("buttonMessage", messageSource.getMessage("input.button", null, locale));

        if (previous != null && !previous.isEmpty()) {
            String previousMsg = messageSource.getMessage("previous.message", new Object[]{previous}, locale);
            model.addAttribute("previousMessage", previousMsg);
        }

        return "input";
    }
}



