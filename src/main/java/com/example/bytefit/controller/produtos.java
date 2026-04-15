package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
@Controller
public class produtos {
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @GetMapping("/produtos")
    public String produto(HttpSession session)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/login";
        }
        List<publicacao> publicacoes = repositorio_de_publicacoes.findAll();
        HashMap<Long , List<String>> imagens_publicacoes = new HashMap<>();
        for(publicacao publicac : publicacoes)
        {
            long id = publicac.getId();
            List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(id);
            List<String> base64s = new ArrayList<>();
            for(imagemPublicacao img : imagens)
            {
                base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
            }
            imagens_publicacoes.put(id, base64s);
        }
        session.setAttribute("publicacoes",publicacoes);
        session.setAttribute("imagens",imagens_publicacoes);
        return "produtos";
    }
}
