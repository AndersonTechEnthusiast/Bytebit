package com.example.bytefit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.PubliRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class excluir_postagem
{
    @Autowired
    private PubliRepository repositorio_de_publicacoes;
    @PostMapping("/excluir_publicacao")
    public String excluir_postagem_do_autor(@RequestParam Long id , HttpSession session)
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
        try
        {
            repositorio_de_publicacoes.deleteById(id);
            return "redirect:/excluir/sucesso";
        }catch(Exception e)
        {
            session.setAttribute("error_ao_excluir" , e.getMessage());
            return "redirect:/excluir/error";
        }
    }
    @GetMapping("/excluir/sucesso")
    public String sucesso_ao_excluir()
    {
        return "/excluir/sucesso";
    }
    @GetMapping("/excluir/error")
    public String error_ao_excluir()
    {
        return "/excluir/error";
    }
}