package com.example.bytefit.controller;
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
public class alterar_dados_do_administrador {
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @PostMapping("/alterar_admin/perfil")
    public String alterar_dados_administrador(HttpSession session , @RequestParam String nome , @RequestParam String email) throws Exception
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
            return "redirect:/admin_error/error_administrador_nao_encontrado";
        }
        String OldNome = Administrador.get().getNome();
        String OldEmail = Administrador.get().getEmail();
        if(!nome.isBlank() && !nome.isEmpty())
        {
            String filterNome = nome.trim();
            if(!filterNome.equals(OldNome))
            {
                Administrador.get().setNome(filterNome);
            }
        }
        if(!email.isBlank() && !email.isEmpty())
        {
            String filterEmail = email.trim();
            if(!filterEmail.equals(OldEmail))
            {
                Administrador.get().setEmail(filterEmail);
            }
        }
        try
        {
            repositorio_de_usuarios.save(Administrador.get());
            return "redirect:/Admin/settings";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado",e.getMessage());
            return "redirect:/error_admin/error_ao_alterar_nome_email_administrador";
        }
    }
    @GetMapping("/error_admin/error_ao_alterar_nome_email_administrador")
    public String redirecionamento_error_edited_dados_profile_administrador(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/error_admin/error_ao_alterar_nome_email_administrador";
    }
}
