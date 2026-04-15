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
public class ver_usuario_from_admin {
    @Autowired
    private UserRepository Repositorio_de_usuarios;
    @PostMapping("/ver_user/ver_user")
    public String ver_usuario(HttpSession session , @RequestParam Long id)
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
            return "redirect:/ver_user/error_found";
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
        return "redirect:/ver_user/ver_user";
    }
    @GetMapping("/ver_user/ver_user")
    public String redirect_ver_usuario()
    {
        return "ver_user/ver_user";
    }
}
