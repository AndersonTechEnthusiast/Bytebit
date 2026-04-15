package com.example.bytefit.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.user;
import com.example.bytefit.model.DOMINIO;
@Controller
public class logout {
    @GetMapping("/logout")
    public String sair(HttpSession session) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            session.invalidate();
            return "redirect:/";
        }
        if(logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            session.invalidate();
            return "redirect:/";
        }
        session.invalidate();
        return "redirect:/";
    }
}
