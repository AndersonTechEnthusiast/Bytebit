package com.example.bytefit.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;

import jakarta.servlet.http.HttpSession;
@Controller
public class excluir_route_publicacao {
    @PostMapping("/remover_public")
    public String redirecionamento_para_exclusao(HttpSession session , @ResquestParam Long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/logout";
        }
        session.setAttribute("publicacao_id", id);
        return "redirect:/excluir/excluir";
    }
    @GetMapping("/excluir/excluir")
    public String excluir_publicacao_do_autor()
    {
        return "/excluir/excluir";
    }
}
