package com.example.bytefit.controller;
import java.util.Base64;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class page_delete_user {
    @Autowired
    private UserRepository repositorio_do_usuario;
    @PostMapping("../deletar_usuario")
    public String deletar_usuario_redirecionamento_pagina(HttpSession session , @RequestParam Long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/logout";
        }
        if(!logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/logout";
        }
        Optional<user> usuario = repositorio_do_usuario.findById(id);
        if(usuario.isEmpty())
        {
            return "redirect:/deletar_user/error_delete_not_found";
        }
        String foto = "";
        if(usuario.get().getAcesso() != null)
        {
            foto = Base64.getEncoder().encodeToString(usuario.get().getFoto());
        }
        session.setAttribute("usuario", usuario.get());
        session.setAttribute("foto", foto);
        return "redirect:/deletar_user/deletar_user";
    }
    @GetMapping("/deletar_user/error_delete_not_found")
    public String redirecionamento_page_deletar_usuario_error_not_found(HttpSession session)
    {
        return "/deletar_user/error_delete_not_found";
    }
    @GetMapping("/deletar_user/deletar_user")
    public String redirecionamento_page_deletar_usuario_deletar_usuario(HttpSession session)
    {
        session.getAttribute("usuario");
        session.getAttribute("foto");
        return "/deletar_user/deletar_user";
    }
}
