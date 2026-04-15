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
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
@Controller
public class editar_publicacao {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @PostMapping("/editar_public")
    public String edit_pub(HttpSession session , @RequestParam Long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/"; 
        }
        HashMap<String , List<Object>> EDITAR = new HashMap<>();
        List<Object> Publicante_Dados = new ArrayList<>();
        HashMap<Long , String> IMAGES = new HashMap<>(); 
        Optional<publicacao> publicacion = repositorio_de_publicacoes.findById(id);
        if(publicacion.isEmpty())
        {
            return "redirect:/editar/post_not_found";
        }
        List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(id);
        if(imagens.isEmpty())
        {
            return "redirect:/editar/post_not_found";
        }
        Publicante_Dados.add(publicacion.get());
        for(imagemPublicacao imagem : imagens)
        {
            IMAGES.put(imagem.getId() , Base64.getEncoder().encodeToString(imagem.getImagem()));
        }
        EDITAR.put("publicante" , Publicante_Dados);
        session.setAttribute("editar", EDITAR);
        session.setAttribute("imagens",IMAGES);
        return "redirect:/editar/formulario_de_edicao";
    }
    @GetMapping("/editar/formulario_de_edicao")
    public String redirecionamento_edit_publi()
    {
        return "/editar/formulario_de_edicao";
    }
    @GetMapping("/editar/post_not_found")
    public String redirecionamento_edit_publi_error()
    {
        return "/editar/post_not_found";
    }
}