package com.example.bytefit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FAQ {
    @GetMapping("/FAQ")
    public String perguntas_frequentes()
    {
        return "FAQ";
    }
}
