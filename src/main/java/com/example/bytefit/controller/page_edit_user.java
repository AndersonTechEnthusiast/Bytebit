package com.example.bytefit.controller;
import java.util.Base64;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class page_edit_user {
    @Autowired
    private UserRepository Repositorio_de_usuarios;
    @PostMapping("/editar_user/editar_user")
    public String redirect_edit_user(HttpSession session , @RequestParam Long id)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/logout";
        }
        if(!logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/logout";
        }
        Optional<user> usuario = Repositorio_de_usuarios.findById(id);
        if(usuario.isEmpty())
        {
            return "redirect:/editar_user/error_found";
        }
        String foto = "";
        if(usuario.get().getFoto() == null)
        {
            foto = "null";
        }
        else
        {
            foto = Base64.getEncoder().encodeToString(usuario.get().getFoto());
        }
        session.setAttribute("usuario", usuario.get());
        session.setAttribute("foto", foto);
        return "redirect:/editar_user/editar_user";
    }
    @GetMapping("/editar_user/error_found")
    public String error_template_edit_user()
    {
        return "/editar_user/error_found";
    }
    @GetMapping("/editar_user/editar_user")
    public String editar_template_edit_user()
    {
        return "/editar_user/editar_user";
    }
}
