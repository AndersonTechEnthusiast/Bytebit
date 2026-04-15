package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class delete_postagem_by_admin {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @PostMapping("/deletar_postagem_by_admin")
    public String redirecionamento_page_delete_post_by_admin(HttpSession session , @RequestParam Long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/logout";
        }
        Optional<publicacao> publi = repositorio_de_publicacoes.findById(id);
        if(publi.isEmpty())
        {
            return "redirect:/delete_post/not_found_post_for_delete";
        }
        HashMap<Long , List<String>> imagens = new HashMap<>();
        List<String> base64s = new ArrayList<>();
        List<imagemPublicacao> imagens_publicacao = repositorio_de_imagens.findImagemByIdPublicacao(publi.get().getId());
        for(imagemPublicacao img : imagens_publicacao)
        {
            base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
        }
        imagens.put(publi.get().getId(), base64s);
        session.setAttribute("publicacao",publi.get());
        session.setAttribute("imagens", imagens);
        return "redirect:/delete_post/delete_post";
    }
    @GetMapping("/delete_post/delete_post")
    public String redirecionamento_for_page_delete_post_if_exists(HttpSession session)
    {
        session.getAttribute("publicacao");
        session.getAttribute("imagens");
        return "/delete_post/delete_post";
    }
    @GetMapping("/delete_post/not_found_post_for_delete")
    public String redirecionamento_for_page_delete_post_if_not_exists()
    {
        return "/delete_post/not_found_post_for_delete";
    }
}
