package com.example.bytefit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.ComentarioRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class postar_comentario {
    @Autowired
    private ComentarioRepository repositorio_de_comentarios;
    @PostMapping("/salvar-comentario")
    public String publicar_comentarios(HttpSession session , @RequestParam String comentario , @RequestParam Long idPublicacao , @RequestParam Long idDoUsuario , @RequestParam String idDoPublicante)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        comentarios comentar = new comentarios();
        comentar.setIdDoUsuario(idDoUsuario);
        comentar.setIdDaPublicacao(idPublicacao);
        comentar.setIdDoPublicante(Long.valueOf(idDoPublicante));
        comentar.setComentario(comentario);
        comentar.setAcesso(logado.getAcesso());
        comentar.setNomeDoComentarista(logado.getNome());
        try
        {
            repositorio_de_comentarios.save(comentar);
            return "redirect:/comentar/sucesso_ao_comentar";
        }catch(Exception e)
        {
            session.setAttribute("error_ao_comentar", e.getMessage());
            return "redirect:/comentar/error_ao_comentar";
        }
    }
    @GetMapping("/comentar/sucesso_ao_comentar")
    public String sucesso_no_comentario()
    {
        return "/comentar/sucesso_ao_comentar";
    }
    @GetMapping("/comentar/error_ao_comentar")
    public String error_ao_comentar()
    {
        return "/comentar/error_ao_comentar";
    }
}
