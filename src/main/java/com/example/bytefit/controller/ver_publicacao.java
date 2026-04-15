package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.repository.UserRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
@Controller
public class ver_publicacao {
    @Autowired
    private UserRepository Repositorio_do_publicante;
    @Autowired
    private PubliRepository Repositorio_das_publicacoes;
    @Autowired
    private ImagemRepository Repositorio_das_imagens_da_publicacao;
    @PostMapping("/ver_public")
    public String ver_public(HttpSession session , @RequestParam long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        
        // puxar todos os dados dessa publicacao
        // Optional<[Repositorio]> = evita voltar null e dar erro , se existir volta o Objeto inteiro , podendo usar o Optional.get() , caso esteja vazio , volta Optional.isEmpty() = true
        Optional<publicacao> publicacao_do_publicante = Repositorio_das_publicacoes.findById(id);
        if(publicacao_do_publicante.isEmpty())
        {
            return "redirect:/error_desconhecido";
        }
        // .get() abre o Optional<[Repositorio]>
        publicacao publi = publicacao_do_publicante.get();
        List<imagemPublicacao> imagens_da_publicacao = Repositorio_das_imagens_da_publicacao.findImagemByIdPublicacao(publi.getId());
        if(imagens_da_publicacao.isEmpty())
        {
            return "redirect:/error_desconhecido";
        }
        List<String> Base64s = new ArrayList<>();
        for(imagemPublicacao imagem : imagens_da_publicacao)
        {
            Base64s.add(Base64.getEncoder().encodeToString(imagem.getImagem()));
        }
        Optional<user> publicante = Repositorio_do_publicante.findById(Long.valueOf(publi.getIdDoPublicante()));
        if(publicante.isEmpty())
        {
            return "redirect:/error_desconhecido";
        }
        user publicante_dados = publicante.get();
        List<String> dados_publicante = new ArrayList<>();
        dados_publicante.add(publicante_dados.getNome());
        dados_publicante.add(publicante_dados.getEmail());
        dados_publicante.add(Base64.getEncoder().encodeToString(publicante_dados.getFoto()));
        dados_publicante.add(String.valueOf(publicante_dados.getId()));
        session.setAttribute("publicacao",publi);
        session.setAttribute("imagens", Base64s);
        session.setAttribute("publicante",dados_publicante);
        return "redirect:/postagens/ver";
    }
    @GetMapping("/postagens/ver")
    public String ver_postagens(HttpSession session)
    {
        session.getAttribute("usuario_logado");
        session.getAttribute("publicacao");
        session.getAttribute("imagens");
        return "postagens/ver";
    }
    @GetMapping("/error_desconhecido")
    public String error_desconhecido()
    {
        return "error_desconhecido";
    }
}
