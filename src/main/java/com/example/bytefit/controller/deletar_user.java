package com.example.bytefit.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.favoritos;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.AvaliacaoRepository;
import com.example.bytefit.repository.ComentarioRepository;
import com.example.bytefit.repository.FavoritePostRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class deletar_user {
    @Autowired
    private UserRepository repositorio_do_usuario;
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired 
    private ComentarioRepository repositorio_de_comentarios;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacao;
    @Autowired
    private FavoritePostRepository repositorio_de_favoritos;
    @PostMapping("/confirmar_deletar")
    public String deletar_usuario(HttpSession session , @RequestParam Long id)
    {
        try
        {
            Optional<user> usuario = repositorio_do_usuario.findById(id);
            if(usuario.isEmpty())
            {
                session.setAttribute("error_encontrado","usuario não foi encontrado");
                return "redirect:/deletar_user/error_delete_not_deleted";
            }
            if(usuario.get().getAcesso().equals(DOMINIO.ADMIN))
            {
                return "redirect:/delete_user/block";
            }
            if(usuario.get().getAcesso().equals(DOMINIO.PUBLICANTE))
            {
                // busca as avaliações das publicações desse publicante
                List<avaliacoes> avaliacoes_posts = repositorio_de_avaliacao.findByIdDoPublicante(id);
                // busca os comentarios das publicações desse publicante
                List<comentarios> comentarios_posts = repositorio_de_comentarios.findByIdDoPublicante(id);
                // busca os favoritos das publicações desse publicante
                List<favoritos> favoritos_posts = repositorio_de_favoritos.findByIdDoPublicante(id);
                // busca as publicações do publicante
                List<publicacao> publicacoes = repositorio_de_publicacoes.findByIdDoPublicante(id);
                
                // deleta as avaliações
                if(!avaliacoes_posts.isEmpty())
                {
                    for(avaliacoes av : avaliacoes_posts)
                    {
                        repositorio_de_avaliacao.delete(av);
                    }
                }
                // deleta os comentarios
                if(!comentarios_posts.isEmpty())
                {
                    for(comentarios com : comentarios_posts)
                    {
                        repositorio_de_comentarios.delete(com);
                    }
                }
                // deleta os favoritos
                if(!favoritos_posts.isEmpty())
                {
                    for(favoritos fav : favoritos_posts)
                    {
                        repositorio_de_favoritos.delete(fav);
                    }
                }
                // deleta as publicações
                if(!publicacoes.isEmpty())
                {
                    for(publicacao pub : publicacoes)
                    {
                        long id_pub = pub.getId();
                        List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(id_pub);
                        for(imagemPublicacao img : imagens)
                        {
                            repositorio_de_imagens.delete(img);
                        }
                        repositorio_de_publicacoes.delete(pub);
                    }
                }
            }
            repositorio_do_usuario.delete(usuario.get());
            return "redirect:/deletar_user/sucessos";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado",e.getMessage());
            return "redirect:/deletar_user/error_delete_not_deleted";
        }
    }
    @GetMapping("/deletar_user/sucessos")
    public String redirecionar_deletar_usuario_error_deleted(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/deletar_user/sucessos";
    }
    @GetMapping("/deletar_user/error_delete_not_deleted")
    public String redirecionar_deletar_usuario_sucesso_deleted(HttpSession session)
    {
        return "/deletar_user/error_delete_not_deleted";
    }
    @GetMapping("/delete_user/block")
    public String redirecionar_deletar_usuario_bloqueado_deleted()
    {
        return "/delete_user/block";
    }
    
}
