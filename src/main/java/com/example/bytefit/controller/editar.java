package com.example.bytefit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import com.example.bytefit.model.DOMINIO;
@Controller
public class editar {
    @Autowired
    private UserRepository Repositorio;
    @Transactional
    @PostMapping("/editar")
    public String editor(@RequestParam String nome , @RequestParam String email , @RequestParam String senha , @RequestParam MultipartFile foto , HttpSession session , Model model) throws Exception
    {
        user logado = (user) session.getAttribute("usuario_logado");
        if(logado == null)
        {
            return "redirect:logout";
        }
        String foto_nome = foto.getOriginalFilename();
        String foto_tipo = foto.getContentType();
        long foto_tamanho = foto.getSize();
        byte[] foto_bytes = foto.getBytes();
        long KB = Math.round(foto_tamanho/1000);
        long MB = Math.round(KB/1000);
        long GB = Math.round(MB/1000);
        user usuario = Repositorio.findById(logado.getId()).orElse(logado);
        if(nome != null && !nome.isBlank())
        {
            usuario.setNome(nome);
        }
        if(email != null && !email.isBlank())
        {
            user EmailExistente = Repositorio.findByEmail(email); // busca se o email mencionado na edição ja existe no banco
            // se ele existe | EmailExistente != null 
            // mas o id do email que ja existe não for igual ao email do usuario logado | !EmailExistente.getId().equals(logado.getId())
            if(EmailExistente != null && !EmailExistente.getId().equals(logado.getId()))
            {
                // retorna ao error
                return "redirect:/error_page";
                // afinal um usuario , não pode alterar o email de outra pessoa de id diferente
            }
            usuario.setEmail(email);
        }
        if(senha != null && !senha.isBlank())
        {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            usuario.setSenha(encoder.encode(senha));
        }
        if(foto != null && !foto.isEmpty())
        {
            usuario.setTipo(foto_tipo);
            usuario.setBytes(foto_tamanho);
            usuario.setFoto(foto_bytes);
            usuario.setNomeDaFoto(foto_nome);
            usuario.setKB(KB);
            usuario.setGB(GB);
            usuario.setMB(MB);
        }
        // salva a edição no Banco de Dados
        Repositorio.save(usuario);
        // atualiza a sessão (login)
        session.setAttribute("usuario_logado",usuario);
        // retorna a publicante/perfil se for publicante
        if(logado.getAcesso().equals(DOMINIO.PUBLICANTE))
        {
            return "redirect:/publicante/profile";
        }
        // retorna a Admin/settings se for Administrador
        if(logado.getAcesso().equals(DOMINIO.ADMIN))
        {
            return "redirect:/Admin/settings";
        }
        // retorna a view.html se for usuario
        return "redirect:/view";
    }
    @GetMapping("/error_page")
    public String error_caminho()
    {
        return "redirect:/error_page";
    }
}