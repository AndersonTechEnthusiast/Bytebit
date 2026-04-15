package com.example.bytefit.controller;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.ImagemRepository;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.imagemPublicacao;
@Controller
public class editar_as_publicacaoes {
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @Autowired
    private ImagemRepository repositorio_de_imagens;
    @PostMapping("/editar_minhas_publicacoes")
    public String editar_publicacoes(
        HttpSession session , 
        @RequestParam Long id ,
        @RequestParam String sku,
        @RequestParam String nome,
        @RequestParam String marca,
        @RequestParam String modelo,
        @RequestParam String publicante,
        @RequestParam String emailPublicante,
        @RequestParam Long idDoPublicante,
        @RequestParam String dataPublicacao,
        @RequestParam String descricao,
        @RequestParam String nomeDaInterface,
        @RequestParam Double preco,
        @RequestParam Long estoque,
        @RequestParam String garantia,
        @RequestParam Long capacidadeDeMemoria,
        @RequestParam Long kB,
        @RequestParam Long mB,
        @RequestParam Long gB,
        @RequestParam Long tB,
        @RequestParam Long pB,
        @RequestParam Long eB,
        @RequestParam Long zB,
        @RequestParam Long yB,
        @RequestParam(required = false , defaultValue = "0") Long bom,
        @RequestParam(required = false , defaultValue = "0") Long medio,
        @RequestParam(required = false , defaultValue = "0") Long ruim,
        @RequestParam boolean publicado,
        @RequestParam String categoria,
        @RequestParam(required = false) List<MultipartFile> novasImagens,
        @RequestParam(required = false) List<Long> imagemParaRemover
    ) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/";
        }
        HashMap<String , Boolean> confirmacao = new HashMap<>();
        HashMap<String , String> messagens = new HashMap<>();
        Optional<publicacao> publi = repositorio_de_publicacoes.findById(id);
        if(publi.isEmpty())
        {
            return "redirect:/editar/error_editar";
        }
        // verifique se existe dados vindo do formulario , e se esses dados são iguais aos dados do banco de dados
        if(!sku.isBlank())
        {
            // se o valor do banco de dados não for igual ao valor oferecido pelo publicante , troque o valor
            if(!publi.get().getSku().equals(sku))
            {
                publi.get().setSku(sku);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("sku", true);

                }catch(Exception e)
                {
                    confirmacao.put("sku", false);
                    messagens.put("sku",e.getMessage());
                }
            }
        }
        if(!nome.isBlank())
        {
            if(!publi.get().getNome().equals(nome))
            {
                publi.get().setNome(nome);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("nome",true);
                }catch(Exception e)
                {
                    confirmacao.put("nome", false);
                    messagens.put("nome",e.getMessage());
                }
            }
        }
        if(!marca.isBlank())
        {
            if(!publi.get().getMarca().equals(marca))
            {
                publi.get().setMarca(marca);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("marca" , true);
                }catch(Exception e)
                {
                    confirmacao.put("marca",false);
                    messagens.put("marca",e.getMessage());
                }
            }
        }
        if(!modelo.isBlank())
        {
            if(!publi.get().getModelo().equals(modelo))
            {
                publi.get().setModelo(modelo);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("modelo", true);
                }catch(Exception e)
                {
                    confirmacao.put("modelo" , false);
                    messagens.put("modelo", e.getMessage());
                }
            }
        }
        if(!publicante.isBlank())
        {
            if(!publi.get().getPublicante().equals(publicante))
            {
                publi.get().setPublicante(publicante);
                try{
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("publicante",true);
                }catch(Exception e)
                {
                    confirmacao.put("publicante", false);
                    messagens.put("publicante",e.getMessage());
                }
            }   
        }
        if(!emailPublicante.isBlank())
        {
            if(!publi.get().getEmailPublicante().equals(emailPublicante))
            {
                publi.get().setEmailPublicante(emailPublicante);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("emailPublicante",true);
                }catch(Exception e)
                {
                    confirmacao.put("emailPublicante",false);
                    messagens.put("emailPublicante",e.getMessage());
                }
            }
        }
        if(!dataPublicacao.isBlank())
        {
            if(!publi.get().getDataPublicacao().equals(dataPublicacao))
            {
                publi.get().setDataPublicacao(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("dataPublicacao", true);
                }
                catch(Exception e)
                {
                    confirmacao.put("dataPublicacao", false);
                    messagens.put("dataPublicacao",e.getMessage());
                }
            }
        }
        if(!descricao.isBlank())
        {
            if(!publi.get().getDescricao().equals(descricao))
            {
                publi.get().setDescricao(descricao);
                try{
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("descricao", true);
                } catch (Exception e) {
                    confirmacao.put("descricao", false);
                    messagens.put("descricao",e.getMessage());
                }
            }
        }
        if(!nomeDaInterface.isBlank())
        {
            if(!publi.get().getNomeDaInterface().equals(nomeDaInterface))
            {
                publi.get().setNomeDaInterface(nomeDaInterface);
                try{
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("nomeDaInterface", true);
                }catch(Exception e)
                {
                    confirmacao.put("nomeDaInterface", false);
                    messagens.put("nomeDaInterface",e.getMessage());
                }
            }
        }
        if(!preco.equals(publi.get().getPreco()))
        {
            publi.get().setPreco(preco);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("preco", true);
            }catch(Exception e)
            {
                confirmacao.put("preco", false);
                messagens.put("preco", e.getMessage());
            }
        }
        if(!estoque.equals(publi.get().getEstoque()))
        {
            publi.get().setEstoque(estoque);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("estoque", true);
            }catch(Exception e)
            {
                confirmacao.put("estoque",false);
                messagens.put("estoque", e.getMessage());
            }
        }
        if(!garantia.isBlank())
        {
            if(publi.get().getGarantia().equals(garantia))
            {
                publi.get().setGarantia(garantia);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("garantia", true);
                }catch(Exception e)
                {
                    confirmacao.put("garantia",false);
                    messagens.put("garantia",e.getMessage());
                }
            }
        }
        if(!capacidadeDeMemoria.equals(publi.get().getCapacidadeDeMemoria()))
        {
            long new_kb = capacidadeDeMemoria/1000;
            long new_mb = new_kb/1000;
            long new_gb = new_mb/1000;
            long new_tb = new_gb/1000;
            long new_pb = new_tb/1000;
            long new_eb = new_pb/1000;
            long new_zb = new_eb/1000;
            long new_yb = new_zb/1000;
            publi.get().setCapacidadeDeMemoria(capacidadeDeMemoria);
            publi.get().setKB(new_kb);
            publi.get().setMB(new_mb);
            publi.get().setGB(new_gb);
            publi.get().setTB(new_tb);
            publi.get().setPB(new_pb);
            publi.get().setEB(new_eb);
            publi.get().setZB(new_zb);
            publi.get().setYB(new_yb);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("capacidadeDeMemoria",true);
            }catch(Exception e)
            {
                confirmacao.put("capacidadeDeMemoria", false);
                messagens.put("capacidadeDeMemoria",e.getMessage());
            }
        }
        if(!bom.equals(publi.get().getBom()))
        {
            publi.get().setBom(bom);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("bom",true);    
            }catch(Exception e)
            {
                confirmacao.put("bom",false);
                messagens.put("bom",e.getMessage());
            }
        }
        if(!medio.equals(publi.get().getMedio()))
        {
            publi.get().setMedio(medio);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("medio",true);
            }catch(Exception e)
            {
                confirmacao.put("medio",false);
                messagens.put("medio",e.getMessage());
            }
        }
        if(!ruim.equals(publi.get().getRuim()))
        {
            publi.get().setRuim(ruim);
            try{
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("ruim",true);
            }catch(Exception e)
            {
                confirmacao.put("ruim",false);
                messagens.put("ruim",e.getMessage());
            }
        }
        if(publicado != publi.get().getPublicado())
        {
            publi.get().setPublicado(publicado);
            try
            {
                repositorio_de_publicacoes.save(publi.get());
                confirmacao.put("publicado", true);
            }catch(Exception e)
            {
                confirmacao.put("publicado", false);
                messagens.put("publicado",e.getMessage());
            }
        }
        if(!categoria.isBlank())
        {
            if(!categoria.equals(publi.get().getCategoria()))
            {
                publi.get().setCategoria(categoria);
                try
                {
                    repositorio_de_publicacoes.save(publi.get());
                    confirmacao.put("categoria",true);
                }catch(Exception e)
                {
                    confirmacao.put("categoria",false);
                    messagens.put("categoria",e.getMessage());
                }
            }
        }

        // se a variavel "novasImagens" for diferente de vazia "null" , e "&&" o primeiro termo da List<MultipartiFile> novasImagens "novasImagens.get(0).isEmpty()" for diferente "!" de 0 , quer dizer que tem dados , se não , mostre a mensagem de vazia 
        if(novasImagens != null && !novasImagens.get(0).isEmpty())
        {
            
            for(MultipartFile img : novasImagens)
            {
                imagemPublicacao add_news_imagens = new imagemPublicacao();
                add_news_imagens.setImagem(img.getBytes());
                add_news_imagens.setPublicacao(id);
                try
                {
                    repositorio_de_imagens.save(add_news_imagens);
                    confirmacao.put(img.getOriginalFilename(), true);
                }catch(Exception e)
                {
                    confirmacao.put(img.getOriginalFilename(),false);
                    messagens.put(img.getOriginalFilename() , e.getMessage());
                }
            }
        }
        if(imagemParaRemover != null)
        {
            for(Long img : imagemParaRemover)
            {
                if(img != null)
                {
                    repositorio_de_imagens.deleteById(img);
                }
            }
        }
        HashMap<String , String> error_encontrados = new HashMap<>();
        for(Map.Entry<String , Boolean> entry : confirmacao.entrySet())
        {
            String chave = entry.getKey();
            boolean value = entry.getValue();
            if(value != true)
            {
                error_encontrados.put(chave, messagens.get(chave));
            }
        }
        if(error_encontrados.size() > 0)
        {
            List<String> errors_messagens = new ArrayList<>();
            for(Map.Entry<String , String> error : error_encontrados.entrySet())
            {
                errors_messagens.add(error.getValue());
            }
            session.setAttribute("errors_captured",errors_messagens);
            return "redirect:/editar/error_editar";
        }
        else
        {
            return "redirect:/editar/sucesso_edit";
        }
    }
    @GetMapping("/editar/sucesso_edit")
    public String redirecionamento_para_sucesso_edit()
    {
        return "/editar/sucesso_edit";
    }
    @GetMapping("/editar/error_editar")
    public String redirecionamento_para_errors_edit(HttpSession session)
    {
        session.getAttribute("errors_captured");
        return "/editar/error_editar";
    }
}