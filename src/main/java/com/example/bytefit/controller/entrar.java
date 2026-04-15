package com.example.bytefit.controller;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.example.bytefit.seeder.Administrador;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.model.publicacao;

@Controller
public class entrar {
    @Autowired
    private UserRepository Repositorio;
    @Autowired
    private PubliRepository Publicacoes_do_Publicante;
    @Autowired
    private ImagemRepository Imagens_das_publicacao;
    @Transactional
    @PostMapping("/entrar")
    public String entre(@RequestParam String email , @RequestParam String senha , HttpSession session , Model model) throws Exception
    { 
        // importa a criptografia
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // puxa todos os dados do usuario pelo email
        user usuario = Repositorio.findByEmail(email);
        // verifica se o usuário é null
        if(usuario == null)
        {
            // usuario não foi encontrado
            return "redirect:/nao-encontrado";
        }
        if(!encoder.matches(senha, usuario.getSenha()))
        {
            // senha não é igual
            return "redirect:/nao-encontrado";
        }
        // se acesso for diferente de USUÁRIO
        if(!usuario.getAcesso().equals(DOMINIO.USUARIO))
        {
            // verifique qual é
            if(usuario.getAcesso().equals(DOMINIO.PUBLICANTE))
            {
                session.setAttribute("usuario_logado", usuario);
                return "redirect:/publicante/home";
            }
            if(usuario.getAcesso().equals(DOMINIO.ADMIN))
            {
                session.setAttribute("usuario_logado", usuario);
                if(usuario.getFoto() != null)
                {
                    session.setAttribute("perfil",Base64.getEncoder().encodeToString(usuario.getFoto()));
                }
                else
                {
                    session.setAttribute("perfil",null);
                }
                return "redirect:/Admin/home";
            }
        }
        // cria a sessão
        session.setAttribute("usuario_logado", usuario);

        // redireciona para view 
        return "redirect:/view";
    }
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
    @GetMapping("/nao-encontrado")
    public String error_find()
    {
        return "nao-encontrado";
    }
    @GetMapping("/Admin/home")
    public String Admin(HttpSession session)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/403";
        }
        if(!logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/403";
        }
        HashMap<Long , List<String>> imagens_das_publicacoes = new HashMap<>();
        // busca todos os usuarios
        List<user> usuarios_cadastrados = Repositorio.findByAcesso(DOMINIO.USUARIO);
        // busca todos os publicante
        List<user> publicante_cadastrados = Repositorio.findByAcesso(DOMINIO.PUBLICANTE);
        // busca todos as publicações
        List<publicacao> publicacoes_cadastradas = Publicacoes_do_Publicante.findAll();
        // alocando as imagens no id determinado
        for(publicacao publi : publicacoes_cadastradas)
        {
            List<String> base64s = new ArrayList<>();
            List<imagemPublicacao> imagens = Imagens_das_publicacao.findImagemByIdPublicacao(publi.getId());
            for(imagemPublicacao encode : imagens)
            {
                base64s.add(Base64.getEncoder().encodeToString(encode.getImagem()));
            }
            imagens_das_publicacoes.put(publi.getId() , base64s);
        }
        session.setAttribute("usuarios", usuarios_cadastrados);
        session.setAttribute("publicantes", publicante_cadastrados);
        session.setAttribute("publicacoes", publicacoes_cadastradas);
        session.setAttribute("imagens", imagens_das_publicacoes);
        String[] categorias = {"SSD","HD","Pendrive","Cabo","NAS","Outro"};
        for(String categoria : categorias)
        {
            session.setAttribute(categoria, media(categoria));
        }
        return "Admin/home";
    }
    public long media(List<publicacao> lista)
    {
        long quantidade = lista.size();
        if(quantidade == 0)
        {
            return 0;
        }
        double soma = 0;
        for(publicacao list : lista)
        {
            soma = soma + list.getPreco();
        }
        long media = Math.round(soma/quantidade);
        return media;
    }
    @GetMapping("/publicante/home")
    public String publicante(HttpSession session , Model model)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/403";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/403";
        }
        user atualizado = Repositorio.findById(logado.getId()).orElse(logado);
        if(atualizado.getFoto() != null)
        {
            model.addAttribute("foto",Base64.getEncoder().encodeToString(atualizado.getFoto()));
        }
        // buscar a lista de publicacoes do publicante
        List<publicacao> publicacoes = Publicacoes_do_Publicante.findByIdDoPublicante(atualizado.getId());
        long quantidade = Publicacoes_do_Publicante.countByIdDoPublicante(atualizado.getId());
        long SSD = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"SSD");
        long HD = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"HD");
        long Pendrive = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"Pendrive");
        long Cabo = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"Cabo");
        long NAS = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"NAS");
        long outro = Publicacoes_do_Publicante.countByIdDoPublicanteAndCategoria(atualizado.getId(),"Outro");
        List<publicacao> precos = Publicacoes_do_Publicante.findPrecoByIdDoPublicante(atualizado.getId());
        long media_de_precos = media(precos);
        List<publicacao> SSD_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"SSD");
        List<publicacao> HD_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"HD");
        List<publicacao> Pendrive_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"Pendrive");
        List<publicacao> Cabo_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"Cabo");
        List<publicacao> NAS_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"NAS");
        List<publicacao> outro_preco = Publicacoes_do_Publicante.findPrecoByIdDoPublicanteAndCategoria(atualizado.getId(),"Outro");
        long SSD_media = media(SSD_preco);
        long HD_media = media(HD_preco);
        long Pendrive_media = media(Pendrive_preco);
        long Cabo_media = media(Cabo_preco);
        long NAS_media = media(NAS_preco);
        long outro_media = media(outro_preco);
        // Imagens
        HashMap<Long , List<String>> imagem_publicacao = new HashMap<>();
        for(publicacao pub: publicacoes)
        {
            // busca todas as imagens
            List<imagemPublicacao> imagem = Imagens_das_publicacao.findImagemByIdPublicacao(pub.getId());
            // cria uma Lista de Strings(base64)
            List<String> base64s = new ArrayList<>();
            // crie um laço que percorra imagem
            for(imagemPublicacao img: imagem)
            {
                base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
            }
            // adiciona no HashMap
            imagem_publicacao.put(pub.getId(), base64s);
        }
        session.setAttribute("quantidade_de_publicacoes",quantidade);
        session.setAttribute("SSD",SSD);
        session.setAttribute("HD", HD);
        session.setAttribute("Pendrive",Pendrive);
        session.setAttribute("Cabo",Cabo);
        session.setAttribute("NAS",NAS);
        session.setAttribute("outro",outro);
        session.setAttribute("media_dos_precos_totais",media_de_precos);
        session.setAttribute("media_dos_precos_SSD",SSD_media);
        session.setAttribute("media_dos_precos_HD",HD_media);
        session.setAttribute("media_dos_precos_pendrive",Pendrive_media);
        session.setAttribute("media_dos_precos_cabo",Cabo_media);
        session.setAttribute("media_dos_precos_NAS",NAS_media);
        session.setAttribute("media_dos_precos_outro",outro_media);
        session.setAttribute("publicacoes",publicacoes);
        session.setAttribute("fotos", imagem_publicacao);
        return "publicante/home";
    }
    @GetMapping("/403")
    public String error_403()
    {
        return "403";
    }
}