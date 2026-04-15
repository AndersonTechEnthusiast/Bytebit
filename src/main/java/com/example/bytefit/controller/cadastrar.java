package com.example.bytefit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import com.example.bytefit.model.user;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.util.Base64;
import com.example.bytefit.model.DOMINIO;
// import org.springframework.web.bind.annotation.RestController;

// @RestController // RestController = retorna dados
@Controller // retorna HTML
public class cadastrar {
    @Autowired
    private UserRepository userRepository;
    @PostMapping("/cadastrar")
    public String dados(@RequestParam MultipartFile perfil , @RequestParam String nome , @RequestParam String email , @RequestParam String senha , Model model , HttpSession session) throws Exception
    {
        user existente = userRepository.findByEmail(email);
        if(existente != null)
        {
            model.addAttribute("email",email);
            return "409";
        }
        String name_foto = perfil.getOriginalFilename(); // nome do arquivo da imagem
        String name_type = perfil.getContentType(); // tipo do arquivo da imagem
        long num_bytes = perfil.getSize(); // número de bytes da imagem
        long KB = Math.round(num_bytes/1000);
        long MB = Math.round(KB/1000);
        long GB = Math.round(MB/1000);
        // instanciando uma nova classe de criptografia
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // instância a classe user do user.java (model) , instância o model
        user Novousuario = new user();
        Novousuario.setNome(nome);
        Novousuario.setEmail(email);
        Novousuario.setSenha(encoder.encode(senha));
        Novousuario.setFoto(perfil.getBytes());
        Novousuario.setKB(KB);
        Novousuario.setMB(MB);
        Novousuario.setGB(GB);
        Novousuario.setNomeDaFoto(name_foto);
        Novousuario.setTipo(name_type);
        Novousuario.setBytes(num_bytes);
        Novousuario.setAcesso(DOMINIO.USUARIO);
        // o userRepository faz a conexão com o Banco de Dados 
        userRepository.save(Novousuario);
        // HttpSession - faz com que o Spring-boot se lembre do login
        session.setAttribute("usuario_logado", Novousuario);
        // pega na sessão (session) o que ta salvo
        // user usuario - "user" para mostrar que a variavel é do tipo user
        // (user) é para mostrar para o Spring-boot , que o session em questão é um "user" e não um Object , afinal o session (HttpSession) pode guardar qualquer informação e por isso retorna apenas Object e para usar os atributos , .getNome , getEmail , getSenha , ... , ele não deixa sem saber o que é , por isso especificamos (user)
        user usuario = (user) session.getAttribute("usuario_logado");
        model.addAttribute("id",usuario.getId());
        model.addAttribute("nome",usuario.getNome());
        model.addAttribute("email",usuario.getEmail());
        model.addAttribute("senha",usuario.getSenha());
        model.addAttribute("foto",Base64.getEncoder().encodeToString(usuario.getFoto()));
        model.addAttribute("KB",usuario.getKB());
        model.addAttribute("MB",usuario.getMB());
        model.addAttribute("GB",usuario.getGB());
        model.addAttribute("bytes",usuario.getBytes());
        model.addAttribute("acesso",usuario.getAcesso());
        model.addAttribute("tipo",usuario.getTipo());
        model.addAttribute("nome_da_foto",usuario.getNomeDaFoto());
        return "redirect:/view"; // só se usa o 'redirect:/"nome do templade"' , quando se usa o POST
    }
    // quando o usuario recarregar , é necessario ter um @GetMapping para pegar a URL
    @GetMapping("/view")
    public String profile(HttpSession session , Model model)
    {
        // busca se existe usuario logado
        user usuario = (user) session.getAttribute("usuario_logado");
        // se a sessão estiver vazia (null)
        if (usuario == null)
        {
            // retorne ao templade Login
            return "login";
        }
        user atualizado = userRepository.findById(usuario.getId()).orElse(usuario);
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
        return "view";
    }
}
