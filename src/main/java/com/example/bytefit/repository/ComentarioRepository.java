package com.example.bytefit.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bytefit.model.comentarios;
public interface ComentarioRepository extends JpaRepository<comentarios , Long>{
    List<comentarios> findByIdDoUsuario(Long idDoUsuario);
    List<comentarios> findByIdDaPublicacao(Long idDaPublicacao);
    List<comentarios> findByIdDoPublicante(Long idDoPublicante);
}
