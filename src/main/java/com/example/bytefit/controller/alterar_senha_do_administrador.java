package com.example.bytefit.controller;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
@Controller
public class alterar_senha_do_administrador {
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @PostMapping("/alterar_admin/senha")
    public String alterar_senha_administrador(HttpSession session , @RequestParam String novaSenha)
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        if(!logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/logout";
        }
        Optional<user> Administrador = repositorio_de_usuarios.findById(logado.getId());
        if(Administrador.isEmpty())
        {
            return "redirect:/error_admin/not_found_adm_for_edit_password";
        }
        BCryptPasswordEncoder criptografar = new BCryptPasswordEncoder();
        if(criptografar.matches(novaSenha , Administrador.get().getSenha()))
        {
            return "redirect:/admin_error/password_equals";
        }
        Administrador.get().setSenha(criptografar.encode(novaSenha));
        try
        {
            repositorio_de_usuarios.save(Administrador.get());
            return "redirect:/Admin/settings";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado", e.getMessage());
            return "redirect:/admin_error/error_admin_password";
        }
    }
    @GetMapping("/admin_error/error_admin_password")
    public String redirecionamento_error_edited_password_admin(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/admin_error/error_admin_password";
    }
    @GetMapping("/admin_error/password_equals")
    public String redirecionamento_error_password_equals()
    {
        return "/admin_error/password_equals";
    }
    @GetMapping("/error_admin/not_found_adm_for_edit_password")
    public String redirecionamento_error_not_found_admin_for_edited_password()
    {
        return "/error_admin/not_found_adm_for_edit_password";
    }
} 
