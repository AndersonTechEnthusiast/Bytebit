package com.example.bytefit.repository;
import com.example.bytefit.model.imagemPublicacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImagemRepository extends JpaRepository<imagemPublicacao, Long> {
    List<imagemPublicacao> findImagemByIdPublicacao(Long id_da_postagem);
}