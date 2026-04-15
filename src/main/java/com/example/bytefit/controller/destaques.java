package com.example.bytefit.controller;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.user;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.repository.AvaliacaoRepository;
import com.example.bytefit.repository.ComentarioRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class destaques {
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacoes;
    @Autowired
    private ComentarioRepository repositorio_de_comentarios;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @GetMapping("/destaques")
    public String destaque(HttpSession session) throws Exception
    {

        List<comentarios> comentario = repositorio_de_comentarios.findAll();
        java.util.TreeMap<Long, List<Object>> DESTAQUES = new java.util.TreeMap<>(java.util.Comparator.reverseOrder());
        for(comentarios comenter : comentario)
        {
            // busca e aloca , todos os dados dos comentarios
            Long id_do_comentario = comenter.getId();
            Long id_do_publicante = comenter.getIdDoPublicante();
            Long id_da_publicacao = comenter.getIdDaPublicacao();
            Long id_do_usuario = comenter.getIdDoUsuario();
            DOMINIO acesso_do_comentarista = comenter.getAcesso();
            String comentario_do_usuario = comenter.getComentario();

            // busca nas outras tabelas atraves desses dados
            Optional<user> publicante = repositorio_de_usuarios.findById(id_do_publicante);
            Optional<user> usuario = repositorio_de_usuarios.findById(id_do_usuario);
            Optional<publicacao> publicacao = repositorio_de_publicacoes.findById(id_da_publicacao);
            List<imagemPublicacao> imagens = repositorio_de_imagens.findImagemByIdPublicacao(id_da_publicacao);
            Long curtidas = repositorio_de_avaliacoes.countCurtiByIdDaPublicacao(id_da_publicacao);
            Long descurtidas = repositorio_de_avaliacoes.countNaoCurtiByIdDaPublicacao(id_da_publicacao);
            // verifica os dados buscados
            if(publicante.isPresent() && usuario.isPresent() && publicacao.isPresent() && !imagens.isEmpty())
            {
                // se todos estiverem presentes e NÃO-VAZIOS
                // trate-os
                // crie uma array e aloque todas as imagens decodificadas nela
                List<String> imagens_decodificadas = new ArrayList<>();
                for(imagemPublicacao imagem : imagens)
                {
                    String imagem_decodificada = Base64.getEncoder().encodeToString(imagem.getImagem());
                    imagens_decodificadas.add(imagem_decodificada);
                }
                List<Object> destaques = new ArrayList<>();
                destaques.add(publicante.get());
                destaques.add(Base64.getEncoder().encodeToString(publicante.get().getFoto()));
                destaques.add(usuario.get());
                destaques.add(Base64.getEncoder().encodeToString(usuario.get().getFoto()));
                destaques.add(publicacao.get());
                destaques.add(imagens_decodificadas);
                destaques.add(acesso_do_comentarista);
                destaques.add(comentario_do_usuario);
                destaques.add(curtidas);
                destaques.add(descurtidas);
                DESTAQUES.put(curtidas, destaques);
            }
        }
        session.setAttribute("destaques", DESTAQUES);
        return "destaques";
    }
}
