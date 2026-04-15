package com.example.bytefit.controller;
import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.publicacao;
@Controller
public class comentario {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private UserRepository repositorio_de_usuario;
    @PostMapping("/postagens/comentar")
    public String postar_comentario(HttpSession session , @RequestParam Long id_da_postagem , @RequestParam String idPublicante)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        session.setAttribute("id_da_publicacao",id_da_postagem);
        session.setAttribute("id_do_publicante",Long.valueOf(idPublicante));
        return "redirect:/comentar/comentar";
    }
    @GetMapping("comentar/comentar")
    public String redirecionar_comentario(HttpSession session)
    {
        long id_da_publicacao = (long) session.getAttribute("id_da_publicacao");
        long id_do_publicante = (long) session.getAttribute("id_do_publicante");
        Optional<user> publicante = repositorio_de_usuario.findById(id_do_publicante);
        if(publicante.isEmpty())
        {
            return "/logout";
        }
        else
        if(publicante.isPresent())
        {
            Optional<publicacao> publi = repositorio_de_publicacoes.findById(id_da_publicacao);
            if(publi.isEmpty())
            {
                return "/logout";
            }
            else
            if(publi.isPresent())
            {
                session.setAttribute("publicante", publicante.get());
                session.setAttribute("publicacao", publi.get());
                session.setAttribute("imagem_da_publicacao", Base64.getEncoder().encodeToString(publicante.get().getFoto()));
                return "/comentar/comentar";
            }
        }
        return "/comentar/comentar";
    }
}
