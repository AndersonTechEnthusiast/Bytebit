package com.example.bytefit.controller;
import com.example.bytefit.model.user;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.publicacao;
import com.example.bytefit.repository.PubliRepository;
@Controller
public class filter_publicante {
    @Autowired
    private PubliRepository Repositorio;
    @PostMapping("/filtrar_minhas_publicacoes")
    public String filtrar_minhas_publicacoes(HttpSession session , @RequestParam String categoria) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/logout";
        }
        List<publicacao> post = Repositorio.findByIdDoPublicante(logado.getId());
        List<publicacao> pub_categoria = new ArrayList<>();
        for(publicacao p : post)
        {
            String categoria_from_bank = p.getCategoria().toLowerCase();
            String categoria_from_filter = String.valueOf(categoria).toLowerCase();
            if(categoria_from_bank.equals(categoria_from_filter))
            {
                pub_categoria.add(p);
            }
        }
        if(pub_categoria.size() == 0)
        {
            session.setAttribute("categoria",categoria);
            return "redirect:/filtro/nao_encontrado";
        }
        session.setAttribute("filtros_encontrados", pub_categoria);
        return "redirect:/filtro/resultado";
    }
    @GetMapping("/filtro/nao_encontrado")
    public String filtro_nao_encontrado(HttpSession session)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "/logout";
        }
        session.getAttribute("categoria");
        return "/filtro/nao_encontrado";
    }
    @GetMapping("/filtro/resultado")
    public String filtro_encontrado(HttpSession session , Model model)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "/";
        }
        if(!logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "/logout";
        }
        return "/filtro/resultado";
    }
}
