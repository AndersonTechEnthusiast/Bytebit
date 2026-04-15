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
public class edit_user {
    @Autowired
    private UserRepository Repositorio_de_Usuarios;
    @PostMapping("/editar_acesso_usuario")
    public String alterar_status(HttpSession session , @RequestParam Long id , @RequestParam String acesso)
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
        Optional<user> usuario = Repositorio_de_Usuarios.findById(id);
        if(usuario.isEmpty())
        {
            return "redirect:/editar_user/error_found";
        }
        try
        {
            DOMINIO ACESSO;
            if(acesso.equals("USUARIO"))
            {
                ACESSO = DOMINIO.USUARIO;
            }
            else
            if(acesso.equals("PUBLICANTE"))
            {
                ACESSO = DOMINIO.PUBLICANTE;
            }
            else
            if(acesso.equals("ADMIN"))
            {
                ACESSO = DOMINIO.ADMIN;
            }
            else
            {
                session.setAttribute("error_encontrado", "nenhum dos níveis de acessos , correspondem ao utilizado pelo sistema NextByte , por favor tente novamente");
                return "redirect:/editar_user/error_not_edited";
            }
            String Mensagem = "O Usuário de Nome: "+ usuario.get().getNome() +" e Id: "+ String.valueOf(usuario.get().getId()) + " , teve seu Nível de Acesso: "+ acesso +" alterado para: "+ String.valueOf(ACESSO) +". com Sucesso";
            usuario.get().setAcesso(ACESSO);
            Repositorio_de_Usuarios.save(usuario.get());
            session.setAttribute("sucesso", Mensagem);
            return "redirect:/editar_user/sucessos";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado", e.getMessage());
            return "redirect:/editar_user/error_not_edited";
        }
    }
    @GetMapping("/editar_user/error_not_edited")
    public String error_ao_editar_usuario(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/editar_user/error_not_edited";
    }
    @GetMapping("/editar_user/sucessos")
    public String sucesso_ao_editar_usuario(HttpSession session)
    {
        session.getAttribute("sucesso");
        return "/editar_user/sucessos";
    }
}
