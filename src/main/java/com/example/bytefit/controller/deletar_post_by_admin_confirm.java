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
public class deletar_post_by_admin_confirm {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @PostMapping("/confirmar_deletar_postagem_by_admin")
    public String confirm_delete(HttpSession session , @RequestParam Long id)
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
        try
        {
            List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(id);
            for(imagemPublicacao img : imagens)
            {
                repositorio_de_imagens.delete(img);
            }
            repositorio_de_publicacoes.delete(publi.get());
            return "redirect:/delete_post/sucesso";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado", e.getMessage());
            return "redirect:/delete_post/error_delete";
        }
    }
    @GetMapping("/delete_post/sucesso")
    public String redirecionamento_for_sucesso_delete_post_by_admin()
    {
        return "/delete_post/sucesso";
    }
    @GetMapping("/delete_post/error_delete")
    public String redirecionamento_for_error_delete_post_by_admin(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/delete_post/error_delete";
    }
}
