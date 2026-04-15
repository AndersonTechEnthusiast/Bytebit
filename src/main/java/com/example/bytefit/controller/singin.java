package com.example.bytefit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class singin {
    @GetMapping("/singin")
    public String cadastrar()
    {
        return "singin";
    }
}
