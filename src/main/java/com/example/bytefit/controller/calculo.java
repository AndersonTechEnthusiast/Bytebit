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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.bytefit.model.avaliacoes;
import com.example.bytefit.model.comentarios;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.repository.AvaliacaoRepository;
import com.example.bytefit.repository.ComentarioRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class calculo {
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @Autowired
    private ComentarioRepository repositorio_de_comentarios;
    @Autowired
    private AvaliacaoRepository repositorio_de_avaliacoes;
    public Long Unidades_de_Capacidades(publicacao p , String unidade)
    {
        HashMap<String , Long> Unidades_De_Armazenamento = new HashMap<>();
        Unidades_De_Armazenamento.put("bytes",p.getCapacidadeDeMemoria());
        Unidades_De_Armazenamento.put("kb",p.getKB());
        Unidades_De_Armazenamento.put("mb",p.getMB());
        Unidades_De_Armazenamento.put("gb",p.getGB());
        Unidades_De_Armazenamento.put("tb",p.getTB());
        Unidades_De_Armazenamento.put("pb",p.getPB());
        Unidades_De_Armazenamento.put("eb",p.getEB());
        Unidades_De_Armazenamento.put("zb",p.getZB());
        Unidades_De_Armazenamento.put("yb",p.getYB());
        String UNIDADE = unidade.toLowerCase();
        return Unidades_De_Armazenamento.get(UNIDADE);
    }
    @PostMapping("/calculo")
    public String Orcamento(HttpSession session ,  @RequestParam Double valor, @RequestParam String unidade, @RequestParam Double orcamento)
    {
        List<publicacao> publicacoes = repositorio_de_publicacoes.findAll();
        HashMap<Long, List<String>> imagens_transcritas = new HashMap<>();
        HashMap<Long, List<String>> comentarios_publicados = new HashMap<>();
        HashMap<Long, Long> Curtidas_das_publicacoes = new HashMap<>();
        HashMap<Long, Long> NaoCurtidas_das_publicacoes = new HashMap<>();
        HashMap<Long, publicacao> publicacao_completa = new HashMap<>();
        HashMap<Long , Double> diferencas_de_capacidades = new HashMap<>();
        List<Double> diferencas = new ArrayList<>();
        List<Long> ids_de_postagens_com_capacidade_compatativel_ou_proximas_a_capacidade_desejada = new ArrayList<>();
        HashMap<Long , Double> diferencas_de_precos = new HashMap<>();
        List<Double> diferencas_precos = new ArrayList<>();
        List<Long> id_de_postagens_com_precos_compaivel_ou_proximas_ao_preco_desejado = new ArrayList<>();
        for(publicacao publi : publicacoes)
        {
            Long id = publi.getId();
            long capacidade = Unidades_de_Capacidades(publi, unidade);
            diferencas.add(Math.abs(capacidade - valor));
            diferencas_de_capacidades.put(id , Math.abs(capacidade - valor));
        }
        for(Map.Entry<Long , Double> entry : diferencas_de_capacidades.entrySet())
        {
            long chave_capacidade = entry.getKey();
            Double valor_capacidade = entry.getValue();
            if(valor_capacidade.equals(Collections.min(diferencas)))
            {
                ids_de_postagens_com_capacidade_compatativel_ou_proximas_a_capacidade_desejada.add(chave_capacidade);
            }
        }
        for(Long id_preco : ids_de_postagens_com_capacidade_compatativel_ou_proximas_a_capacidade_desejada)
        {
            Optional<publicacao> p = repositorio_de_publicacoes.findById(id_preco);
            if(p.isPresent())
            {
                double preco = p.get().getPreco();
                diferencas_precos.add(Math.abs(preco - orcamento));
                diferencas_de_precos.put(p.get().getId(), Math.abs(preco - orcamento));
            }
        }
        for(Map.Entry<Long , Double> entry : diferencas_de_precos.entrySet())
        {
            long chave_preco = entry.getKey();
            Double valor_preco = entry.getValue();
            if(valor_preco.equals(Collections.min(diferencas_precos)))
            {
                id_de_postagens_com_precos_compaivel_ou_proximas_ao_preco_desejado.add(chave_preco);
            }
        }
        for(Long id : id_de_postagens_com_precos_compaivel_ou_proximas_ao_preco_desejado)
        {
            Optional<publicacao> publicacoes_desejadas = repositorio_de_publicacoes.findById(id);
            if(!publicacoes_desejadas.isEmpty())
            {
                List<String> comentarios_postados = new ArrayList<>();
                long Curti = 0;
                long NaoCurti = 0;
                List<String> base64s = new ArrayList<>();
                Long id_da_publicacao = publicacoes_desejadas.get().getId();
                List<comentarios> comentarios_publicacao = repositorio_de_comentarios.findByIdDaPublicacao(id_da_publicacao);
                List<avaliacoes> avaliacoes_publicacao = repositorio_de_avaliacoes.findByIdDaPublicacao(id_da_publicacao);
                List<imagemPublicacao> imagens_publicacao = repositorio_de_imagens.findImagemByIdPublicacao(id_da_publicacao);
                for(comentarios c : comentarios_publicacao)
                {
                    comentarios_postados.add(c.getComentario());
                }
                for(avaliacoes a : avaliacoes_publicacao)
                {
                    Curti = Curti + a.getCurti();
                    NaoCurti = NaoCurti + a.getNaoCurti();
                }
                for(imagemPublicacao img : imagens_publicacao)
                {
                    base64s.add(Base64.getEncoder().encodeToString(img.getImagem()));
                }
                imagens_transcritas.put(id_da_publicacao , base64s);
                comentarios_publicados.put(id_da_publicacao, comentarios_postados);
                Curtidas_das_publicacoes.put(id_da_publicacao, Curti);
                NaoCurtidas_das_publicacoes.put(id_da_publicacao , NaoCurti);
                publicacao_completa.put(id_da_publicacao, publicacoes_desejadas.get());
            }
        }
        session.setAttribute("publicacoes", publicacao_completa);
        session.setAttribute("imagens", imagens_transcritas);
        session.setAttribute("comentarios",comentarios_publicados);
        session.setAttribute("curtidas",Curtidas_das_publicacoes);
        session.setAttribute("naocurtida",NaoCurtidas_das_publicacoes);
        session.setAttribute("orcamento_buscado",orcamento);
        session.setAttribute("capacidade_buscada",valor);
        return "redirect:/resultado";
    }
    @GetMapping("/resultado")
    public String resultado_da_busca(HttpSession session)
    {
        session.getAttribute("publicacoes");
        session.getAttribute("imagens");
        session.getAttribute("comentarios");
        session.getAttribute("curtidas");
        session.getAttribute("naocurtida");
        return "resultado";
    }
}
