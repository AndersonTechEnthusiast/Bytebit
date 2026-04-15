package com.example.bytefit.controller;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.user;
@Controller
public class dados {
    @Autowired
    private UserRepository Repositorio;
    @GetMapping("/dados")
    public String EditarUsuario(Model model , HttpSession session)
    {
        // verifica se está logado
        user logado = (user) session.getAttribute("usuario_logado");
        // se estiver vazio (não tem sessão ligada)
        if(logado == null)
        {
            // atribui uma mensagem
            model.addAttribute("mensagem","precisa fazer login");
            // retorna para o "Home"
            return "index";
        }
        // buscar os dados
        user atualizado = Repositorio.findById(logado.getId()).orElse(logado);
        model.addAttribute("id",atualizado.getId());
        model.addAttribute("nome",atualizado.getNome());
        model.addAttribute("email",atualizado.getEmail());
        model.addAttribute("senha",atualizado.getSenha());
        model.addAttribute("foto",Base64.getEncoder().encodeToString(atualizado.getFoto()));
        model.addAttribute("KB",atualizado.getKB());
        model.addAttribute("MB",atualizado.getMB());
        model.addAttribute("GB",atualizado.getGB());
        model.addAttribute("bytes",atualizado.getBytes());
        model.addAttribute("acesso",atualizado.getAcesso());
        model.addAttribute("tipo",atualizado.getTipo());
        model.addAttribute("nome_da_foto",atualizado.getNomeDaFoto());
        return "editar-dados";
    }
}
