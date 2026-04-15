package com.example.bytefit.controller;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.AvaliacaoRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class avaliacao {
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacoes;
    @PostMapping("/postagens/curtir")
    public String avaliacaos(HttpSession session , @RequestParam Long idPublicacao , @RequestParam Long idDoUsuario,  @RequestParam String idPublicante) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        Optional<avaliacoes> likes = repositorio_de_avaliacoes.findByIdDoUsuarioAndIdDaPublicacao(idDoUsuario, idPublicacao);
        // !likes.isPresent() , é o mesmo que likes.isEmpty() , verifica se esta vazio
        // likes.isPresent() , é o mesmo que !likes.isEmpty() , verifica se esta cheio
        // ambos so funcionam se likes for uma variavel Optional<Model>
        if(!likes.isPresent())
        {
            avaliacoes like =new avaliacoes();
            like.setCurti(1);
            like.setNaoCurti(0);
            like.setIdDoPublicante(Long.valueOf(idPublicante));
            like.setIdDoUsuario(idDoUsuario);
            like.setIdDaPublicacao(idPublicacao);
            like.setDataDaAvaliacao(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/YY HH:mm")));
            repositorio_de_avaliacoes.save(like);
        }
        else{
            avaliacoes abrir = likes.get();
            if(abrir.getCurti() == 1)
            {
                return "redirect:/curtidas/bloqueado";
            }
            else
            if(abrir.getCurti() == 0)
            {
                abrir.setCurti(1);
                abrir.setNaoCurti(0);
                repositorio_de_avaliacoes.save(abrir);
                return "redirect:/curtidas/confirmacao_de_curtida";
            }
        }
        return "redirect:/curtidas/confirmacao_de_curtida";
    }
    @PostMapping("/postagens/nao-curti")
    public String nao_curtir(HttpSession session , @RequestParam Long idPublicacao , @RequestParam Long idDoUsuario,  @RequestParam String idPublicante) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        Optional<avaliacoes> deslikes = repositorio_de_avaliacoes.findByIdDoUsuarioAndIdDaPublicacao(idDoUsuario, idPublicacao);
        if(!deslikes.isPresent())
        {
            avaliacoes deslike =new avaliacoes();
            deslike.setCurti(0);
            deslike.setNaoCurti(1);
            deslike.setIdDoPublicante(Long.valueOf(idPublicante));
            deslike.setIdDoUsuario(idDoUsuario);
            deslike.setIdDaPublicacao(idPublicacao);
            deslike.setDataDaAvaliacao(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm")));
            repositorio_de_avaliacoes.save(deslike);
        }
        else
        {
            avaliacoes abrir = deslikes.get();
            if(abrir.getNaoCurti() == 1)
            {
                return "redirect:/curtidas/bloqueado";
            }
            else
            if(abrir.getNaoCurti() == 0)
            {
                abrir.setCurti(0);
                abrir.setNaoCurti(1);
                repositorio_de_avaliacoes.save(abrir);
                return "redirect:/curtidas/confirmacao_de_nao_curtida";
            }
        }
        return "redirect:/curtidas/confirmacao_de_nao_curtida";
    }
    @GetMapping("/curtidas/confirmacao_de_curtida")
    public String confirmacao_curtida(HttpSession session)
    {
        return "/curtidas/confirmacao_de_curtida";
    }
    @GetMapping("/curtidas/confirmacao_de_nao_curtida")
    public String confirmacao_nao_curtida(HttpSession session)
    {
        return "/curtidas/confirmacao_de_nao_curtida";
    }
    @GetMapping("/curtidas/bloqueado")
    public String acao_bloqueada(HttpSession session)
    {
        return "/curtidas/bloqueado";
    }
}
