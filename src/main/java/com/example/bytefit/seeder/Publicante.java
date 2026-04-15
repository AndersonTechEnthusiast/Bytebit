package com.example.bytefit.seeder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import com.example.bytefit.model.user;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.repository.UserRepository;
@Component
public class Publicante implements CommandLineRunner{
    @Autowired
    private UserRepository Repositorio;
    @Override
    public void run(String ... args)
    {
        user email_publicante = Repositorio.findByEmail("ironMynd2004@gmail.com");
        if(email_publicante == null)
        {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            user publicante = new user();
            publicante.setNome("Iron Mynd Publicate");
            publicante.setEmail("ironMynd2004@gmail.com");
            publicante.setFoto(null);
            publicante.setBytes(null);
            publicante.setKB(null);
            publicante.setMB(null);
            publicante.setGB(null);
            publicante.setTipo(null);
            publicante.setNomeDaFoto(null);
            publicante.setSenha(encoder.encode("IronMynd2004"));
            publicante.setAcesso(DOMINIO.PUBLICANTE);
            Repositorio.save(publicante);
        }
    }
}
