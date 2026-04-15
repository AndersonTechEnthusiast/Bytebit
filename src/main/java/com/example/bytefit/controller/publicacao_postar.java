package com.example.bytefit.controller;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.imagemPublicacao;
import com.example.bytefit.repository.PubliRepository;
import com.example.bytefit.repository.ImagemRepository;
import java.util.List;
@Controller
public class publicacao_postar {
    @Autowired
    private ImagemRepository Repositorio_de_imagens;
    @Autowired
    private PubliRepository Repositorio;
    @PostMapping("/publicar")
    public String Postar(
        @RequestParam(required = false) String garantia,
        @RequestParam(required = false) String interface_name,
        @RequestParam(required = false) Long capacidade_de_memoria,
        @RequestParam(required = false) String nome,
        @RequestParam(required = false) String descricao,
        @RequestParam(required = false) String categoria,
        @RequestParam(required = false) String sku,
        @RequestParam(required = false) Double preco,
        @RequestParam(required = false) Long estoque,
        @RequestParam List<MultipartFile> imagens,
        @RequestParam(required = false) String marca,
        @RequestParam(required = false) String modelo,
        HttpSession session,
        RedirectAttributes redirect) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if (logado == null) {
            redirect.addFlashAttribute("msg", "usuario precisa estar logado");
            return "redirect:/logout";
        }
        if (!logado.getAcesso().equals(DOMINIO.PUBLICANTE)) {
            return "redirect:/logout";
        }
        if (Repositorio.existsBySkuAndIdDoPublicante(sku, logado.getId())) {
            redirect.addFlashAttribute("msg", "produto ja existe");
            return "redirect:/publicante/home";
        }
        // calculo de Capacidade Binaria
        long KB = Long.valueOf(Math.round(capacidade_de_memoria/1000));
        long MB = Long.valueOf(Math.round(KB/1000));
        long GB = Long.valueOf(Math.round(MB/1000));
        long TB = Long.valueOf(Math.round(GB/1000));
        long PB = Long.valueOf(Math.round(TB/1000));
        long EB = Long.valueOf(Math.round(PB/1000));
        long ZB = Long.valueOf(Math.round(EB/1000));
        long YB = Long.valueOf(Math.round(ZB/1000));
        // cria e salva a publicação primeiro para ter o ID gerado
        publicacao Publi = new publicacao();
        Publi.setNome(nome);
        Publi.setPublicante(logado.getNome());
        Publi.setEmailPublicante(logado.getEmail());
        Publi.setIdDoPublicante(logado.getId());
        Publi.setBom(null);
        Publi.setMedio(null);
        Publi.setRuim(null);
        Publi.setCapacidadeDeMemoria(capacidade_de_memoria);
        Publi.setDescricao(descricao);
        Publi.setSku(sku);
        Publi.setEstoque(estoque);
        Publi.setPreco(preco);
        Publi.setDataPublicacao(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        Publi.setCategoria(categoria);
        Publi.setNomeDaInterface(interface_name);
        Publi.setPublicado(true);
        Publi.setMarca(marca);
        Publi.setModelo(modelo);
        Publi.setGarantia(garantia);
        Publi.setKB(KB);
        Publi.setMB(MB);
        Publi.setGB(GB);
        Publi.setTB(TB);
        Publi.setPB(PB);
        Publi.setEB(EB);
        Publi.setZB(ZB);
        Publi.setYB(YB);
        Repositorio.save(Publi);
        for(MultipartFile img : imagens)
        {
            imagemPublicacao imagem = new imagemPublicacao();
            imagem.setImagem(img.getBytes());
            imagem.setPublicacao(Publi.getId());
            Repositorio_de_imagens.save(imagem);
        }
        return "redirect:/publicante/home";
    }
}
