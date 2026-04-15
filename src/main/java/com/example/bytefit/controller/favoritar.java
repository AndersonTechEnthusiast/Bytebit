package com.example.bytefit.controller;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.user;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.favoritos;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import com.example.bytefit.repository.FavoritePostRepository;
@Controller
public class favoritar {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @Autowired
    private FavoritePostRepository repositorio_de_favoritos;
    @PostMapping("/favoritar")
    public String favoritar_postagem(HttpSession session , @RequestParam Long id , @RequestParam Long id_do_usuario)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        Optional<publicacao> publi = repositorio_de_publicacoes.findById(id);
        if(publi.isPresent())
        {
            Optional<user> publicante = repositorio_de_usuarios.findById(publi.get().getIdDoPublicante());
            if(publicante.isPresent())
            {
                favoritos favoritar = new favoritos();
                favoritar.setIdDaPublicacao(publi.get().getId());
                favoritar.setIdDoPublicante(publicante.get().getId());
                favoritar.setIdDoUsuario(logado.getId());
                favoritar.setDataDoSalvamento(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                try
                {
                    repositorio_de_favoritos.save(favoritar);
                    return "redirect:/favoritos/sucesso";
                }catch(Exception e)
                {
                    session.setAttribute("error", e.getMessage());
                    return "redirect:/favoritos/error_favoritos";
                }
            }
        }
        return "redirect:/favoritos/error_desconhecido";
    }
    @GetMapping("/favoritos/sucesso")
    public String redirecionamento_para_sucesso_de_favoritos()
    {
        return "/favoritos/sucesso";
    }
    @GetMapping("/favoritos/error_favoritos")
    public String redirecionamento_para_error_de_favoritos()
    {
        return "/favoritos/error_favoritos";
    }
    @GetMapping("/favoritos/error_desconhecido")
    public String redirecionamento_para_error_desconhecido()
    {
        return "/favoritos/error_desconhecido";
    }
}