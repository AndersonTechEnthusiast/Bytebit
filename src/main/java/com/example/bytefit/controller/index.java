package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.AvaliacaoRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class index {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @GetMapping("/")
    public String hello(HttpSession session) {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            List<avaliacoes> maisCurtida = repositorio_de_avaliacoes.findAll();
            HashMap<Long , Long> id_maisCurtidas = new HashMap<>();
            List<Long> curtidas_armazenadas = new ArrayList<>();
            HashMap<Long , List<String>> Imgs = new HashMap<>();
            for(avaliacoes avaliacao : maisCurtida)
            {
                long curtidas = 0;
                curtidas = curtidas + avaliacao.getCurti();
                curtidas_armazenadas.add(curtidas);
                id_maisCurtidas.put(avaliacao.getId(), curtidas);
            }
            Long maiorCurtida = Collections.max(curtidas_armazenadas);
            long id = 0;
            for(Map.Entry<Long , Long> entry : id_maisCurtidas.entrySet())
            {
                Long chave = entry.getKey();
                Long valor = entry.getValue();
                if(valor.equals(maiorCurtida))
                {
                    id = chave;
                }
            }
            
            Optional<avaliacoes> PubliMaiorCurtidas = repositorio_de_avaliacoes.findById(id);
            if(PubliMaiorCurtidas.isEmpty())
            {
                session.setAttribute("destaque","null");   
                return "redirect:/view";
            }
            Optional<publicacao> Publi = repositorio_de_publicacoes.findById(PubliMaiorCurtidas.get().getIdDaPublicacao());
            if(Publi.isEmpty())
            {
                session.setAttribute("destaque","null");   
                return "redirect:/view";
            } 
            List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(Publi.get().getId());
            for(imagemPublicacao img : imagens)
            {
                List<String> base64s = new ArrayList<>();
                base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
                Imgs.put(img.getPublicacao(), base64s);
            }
            session.setAttribute("destaque", Publi.get());
            session.setAttribute("imagens", Imgs);
            return "index"; // 👈 busca o arquivo: templates/index.html
        }
        if(logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/Admin/home";
        }
        if(logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/publicante/home";
        }
        
        return "redirect:/view";
    }
}