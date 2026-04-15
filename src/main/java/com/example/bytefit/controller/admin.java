package com.example.bytefit.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.model.publicacao;

@Controller
public class admin {
    @Autowired
    private UserRepository Repositorio;
    @Autowired
    private PubliRepository Publicacoes_do_Publicante;
    @Autowired
    private ImagemRepository Imagens_das_publicacao;
    public Long media(String categoria)
    {
        // soma
        double soma = 0L;
        Long quantidade = 0L;
        List<publicacao> publi = Publicacoes_do_Publicante.findPrecoByCategoria(categoria);
        if(publi.isEmpty())
        {
            return 0L;
        }
        for(publicacao p : publi)
        {
            soma = soma + p.getPreco();
            quantidade = quantidade + 1;
        }
        return Math.round(soma/quantidade);
    }
    public HashMap<List<Object> , List<String>> products(String categoria)
    {
        HashMap<List<Object> , List<String>> resultado = new HashMap<>();
        List<publicacao> publi = Publicacoes_do_Publicante.findByCategoria(categoria);
        if(publi.isEmpty())
        {
            HashMap<List<Object> , List<String>> vazia = new HashMap<>();
            return vazia;
        }
        for(publicacao post : publi)
        {
            List<String> base64s = new ArrayList<>();
            List<Object> dados = new ArrayList<>();
            long id = post.getId();
            List<imagemPublicacao> imagens = Imagens_das_publicacao.findImagemByIdPublicacao(id);
            for(imagemPublicacao img : imagens)
            {
                base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
            }
            dados.add(post.getId());
            dados.add(post.getNome());
            dados.add(post.getPublicante());
            dados.add(post.getEmailPublicante());
            dados.add(post.getIdDoPublicante());
            dados.add(post.getBom());
            dados.add(post.getMedio());
            dados.add(post.getRuim());
            dados.add(post.getCapacidadeDeMemoria());
            dados.add(post.getDescricao());
            dados.add(post.getSku());
            dados.add(post.getEstoque());
            dados.add(post.getPreco());
            dados.add(post.getDataPublicacao());
            dados.add(post.getCategoria());
            dados.add(post.getPublicado());
            dados.add(post.getNomeDaInterface());
            dados.add(post.getMarca());
            dados.add(post.getModelo());
            dados.add(post.getGarantia());
            dados.add(post.getKB());
            dados.add(post.getMB());
            dados.add(post.getGB());
            dados.add(post.getTB());
            dados.add(post.getPB());
            dados.add(post.getEB());
            dados.add(post.getZB());
            dados.add(post.getYB());
            resultado.put(dados , base64s);
        }
        return resultado;
    }
    @GetMapping("/Admin/users")
    public String users(HttpSession session)
    {
        HashMap<Long , String> fotos = new HashMap<>();
        List<user> usuarios = Repositorio.findAll();
        for(user usuario : usuarios)
        {
            if(usuario.getFoto() != null)
            {
                fotos.put(usuario.getId(), Base64.getEncoder().encodeToString(usuario.getFoto()));
            }
            else
            {
                fotos.put(usuario.getId() , "null");
            }
        }
        session.setAttribute("usuarios", usuarios);
        session.setAttribute("foto_de_perfil_do_usuario", fotos);
        return "/Admin/users";
    }
    @GetMapping("/Admin/public")
    public String publics(HttpSession session)
    {
        HashMap<Long , List<String>> imagens = new HashMap<>();
        List<publicacao> publicacoes = Publicacoes_do_Publicante.findAll();
        for(publicacao pub : publicacoes)
        {
            List<String> base64s = new ArrayList<>();
            long id = pub.getId();
            List<imagemPublicacao> imagens_pub = Imagens_das_publicacao.findImagemByIdPublicacao(id);
            for(imagemPublicacao img_pub : imagens_pub)
            {
                base64s.add(Base64.getEncoder().encodeToString(img_pub.getImagem()));
            }
            imagens.put(id , base64s);
        }
        session.setAttribute("publicacoes", publicacoes);
        session.setAttribute("imagens", imagens);
        return "/Admin/public";
    }
    @GetMapping("/Admin/produtos")
    public String produtos(HttpSession session)
    {
        String[] categorias = {"SSD","HD","Pendrive","Cabo","NAS","Outro"};
        for(String categoria : categorias)
        {
            session.setAttribute(categoria, products(categoria));
            session.setAttribute(categoria + "_media", media(categoria));
        }
        return "/Admin/produtos";
    }
    @GetMapping("/Admin/settings")
    public String settings(HttpSession session)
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
        Optional<user> Administrador = Repositorio.findById(logado.getId());
        if(Administrador.isEmpty())
        {
            return "redirect:/logout";
        }
        session.setAttribute("usuario_logado", Administrador.get());
        if(Administrador.get().getFoto() != null)
        {
            session.setAttribute("perfil",Base64.getEncoder().encodeToString(Administrador.get().getFoto()));
        }
        else
        {
            session.setAttribute("perfil",null);
        }
        return "/Admin/settings";
    }
}
