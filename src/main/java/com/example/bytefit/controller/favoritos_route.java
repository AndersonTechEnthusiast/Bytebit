package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.user;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.favoritos;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.repository.FavoritePostRepository;
import com.example.bytefit.repository.ComentarioRepository;
import com.example.bytefit.repository.AvaliacaoRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
@Controller
public class favoritos_route {
    @Autowired
    private FavoritePostRepository repositorio_de_postagens_favoritas;
    @Autowired
    private ComentarioRepository repositorio_de_comentarios_da_postagens;
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacoes_da_postagens;
    @Autowired
    private ImagemRepository repositorio_de_imagens_da_postagens;
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired 
    private UserRepository repositorio_de_usuarios;
    @GetMapping("/favoritos/favoritos")
    public String my_favorite_posts(HttpSession session)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.USUARIO))
        {
            return "redirect:/";
        }
        List<favoritos> minhas_publicacoes_favoritas = repositorio_de_postagens_favoritas.findByIdDoUsuario(logado.getId());
        if(minhas_publicacoes_favoritas.isEmpty())
        {
            return "/favoritos/nao_possui_favoritos";
        }
        HashMap<Long , List<Object>> FAVORITOS = new HashMap<>();
        for(favoritos favorito : minhas_publicacoes_favoritas)
        {
            Long id = favorito.getId();
            Long id_do_usuario = favorito.getId();
            Long id_do_publicante = favorito.getIdDoPublicante();
            Long id_da_publicacao = favorito.getIdDaPublicacao();
            String data_hora = favorito.getDataDoSalvamento();

            Optional<user> publicante = repositorio_de_usuarios.findById(id_do_publicante);
            Optional<publicacao> publicacao = repositorio_de_publicacoes.findById(id_da_publicacao);
            Long curtidas = repositorio_de_avaliacoes_da_postagens.countCurtiByIdDaPublicacao(id_da_publicacao);
            Long descurtidas = repositorio_de_avaliacoes_da_postagens.countNaoCurtiByIdDaPublicacao(id_da_publicacao);
            Optional<user> usuario = repositorio_de_usuarios.findById(id_do_usuario);
            List<imagemPublicacao> imagens = repositorio_de_imagens_da_postagens.findImagemByIdPublicacao(id_da_publicacao);
            List<comentarios> comentario = repositorio_de_comentarios_da_postagens.findByIdDaPublicacao(id_da_publicacao);
            if(publicante.isPresent() && publicacao.isPresent() && usuario.isPresent() && !imagens.isEmpty())
            {
                List<Object> favoritos = new ArrayList<>();
                for(imagemPublicacao imagem : imagens)
                {
                    favoritos.add(Base64.getEncoder().encodeToString(imagem.getImagem()));
                }
                for(comentarios comenter : comentario)
                {
                    favoritos.add(comenter.getComentario());
                }
                favoritos.add(usuario.get());
                favoritos.add(publicante.get());
                favoritos.add(publicacao.get());
                favoritos.add(curtidas);
                favoritos.add(descurtidas);
                favoritos.add(data_hora);
                favoritos.add(Base64.getEncoder().encodeToString(usuario.get().getFoto()));
                favoritos.add(Base64.getEncoder().encodeToString(publicante.get().getFoto()));
                FAVORITOS.put(id, favoritos);
            }
        }
        session.setAttribute("favoritos", FAVORITOS);
        return "/favoritos/favoritos";
    }
}
