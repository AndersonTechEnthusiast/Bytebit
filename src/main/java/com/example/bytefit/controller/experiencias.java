package com.example.bytefit.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class experiencias {
    @GetMapping("/experiencias")
    public String experiencia()
    {
        return "experiencias";
    }    
}
