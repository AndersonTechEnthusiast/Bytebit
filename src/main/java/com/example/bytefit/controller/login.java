package com.example.bytefit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
// pressione ctrl + . , em cada um
// escreva @Controller
// depois, ao lado do @Controller , pressione ctrl + . , e pressione adicionar o import
// depois
// escreva @GetMapping
// ao lado de @GetMapping , pressione Ctrl + . , e pressione adicionar o import
// @Controller -> informa que é um controller
// @GetMapping -> pega a URL para retornar a algo
@Controller
public class login {
    @GetMapping("/login") // pega a URL de /login
    public String entrar()
    {
        return "login"; // e retorna a esse templade
    }
}
