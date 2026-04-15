package com.example.bytefit.controller;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import com.example.bytefit.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
@Controller
public class alterar_foto_do_administrador {
    @Autowired
    private UserRepository repositorio_de_usuarios;
    @Transactional
    @PostMapping("/alterar_admin/foto")
    public String alterar_foto_administrador(HttpSession session , @RequestParam MultipartFile foto) throws Exception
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
        byte[] new_foto_profile = foto.getBytes();
        String nome_da_nova_foto = foto.getOriginalFilename();
        String tipo_da_nova_foto = foto.getContentType();
        long tamanho_da_nova_foto = foto.getSize();
        long KiloBytes = Math.round(tamanho_da_nova_foto/1000);
        long MegaBytes = Math.round(KiloBytes/1000);
        long GigaBytes = Math.round(MegaBytes/1000);
        Administrador.get().setFoto(new_foto_profile);
        Administrador.get().setNomeDaFoto(nome_da_nova_foto);
        Administrador.get().setTipo(tipo_da_nova_foto);
        Administrador.get().setBytes(tamanho_da_nova_foto);
        Administrador.get().setGB(GigaBytes);
        Administrador.get().setMB(MegaBytes);
        Administrador.get().setKB(KiloBytes);
        try
        {
            repositorio_de_usuarios.save(Administrador.get());
            return "redirect:/Admin/settings";
        }catch(Exception e)
        {
            session.setAttribute("error_encontrado",e.getMessage());
            return "redirect:/admin_error/error_admin";
        }
    }
    @GetMapping("/admin_error/error_administrador_nao_encontrado")
    public String error_not_found_administrador()
    {
        return "/admin_error/error_administrador_nao_encontrado";
    }
    @GetMapping("/admin_error/error_admin")
    public String error_edited_administrador(HttpSession session)
    {
        session.getAttribute("error_encontrado");
        return "/admin_error/error_admin";
    }
}
