package com.example.bytefit.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bytefit.model.favoritos;
public interface FavoritePostRepository extends JpaRepository<favoritos , Long>{
    List<favoritos> findByIdDoUsuario(Long idDoUsuario);
    List<favoritos> findByIdDoPublicante(Long idDoPublicante);
}