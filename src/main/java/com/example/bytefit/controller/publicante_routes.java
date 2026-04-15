package com.example.bytefit.controller;
import java.util.Base64;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.bytefit.model.user;

import jakarta.servlet.http.HttpSession;
@Controller
public class publicante_routes {
    @GetMapping("publicante/minhas_public")
    public String minhas_public(HttpSession session , Model model)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "/";
        }
        if(logado.getFoto() != null)
        {
            model.addAttribute("foto",Base64.getEncoder().encodeToString(logado.getFoto()));
        }
        if(logado.getFoto() == null)
        {
            model.addAttribute("foto",null);
        }
        return "publicante/publicacoes";
    }
    @GetMapping("publicante/nova_public")
    public String nova_public(HttpSession session , Model model)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "/";
        }
        if(logado.getFoto() != null)
        {
            model.addAttribute("foto",Base64.getEncoder().encodeToString(logado.getFoto()));
        }
        if(logado.getFoto() == null)
        {
            model.addAttribute("foto",null);
        }
        return "publicante/nova";
    }
    @GetMapping("publicante/profile")
    public String profile(HttpSession session , Model model)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "/";
        }
        if(logado.getFoto() != null)
        {
            model.addAttribute("foto",Base64.getEncoder().encodeToString(logado.getFoto()));
        }
        if(logado.getFoto() == null)
        {
            model.addAttribute("foto",null);
        }
        return "publicante/perfil";
    }
}
