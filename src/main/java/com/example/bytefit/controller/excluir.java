package com.example.bytefit.controller;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;
@Controller
public class excluir {
    @Autowired
    private UserRepository Repositorio;
    @GetMapping("excluir")
    public String excluir_conta(HttpSession session) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:/";
        }
        Repositorio.deleteById(logado.getId()); // deleta o usuario pelo id logado
        session.invalidate(); // invalida a sessão (logout)
        return "redirect:/"; // redireciona para a pagina "Home"
    }
}
