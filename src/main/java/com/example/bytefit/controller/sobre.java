package com.example.bytefit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class sobre {
    @GetMapping("/sobre")
    public String sobres()
    {
        return "sobre";
    }
}
