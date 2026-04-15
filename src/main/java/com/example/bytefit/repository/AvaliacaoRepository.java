package com.example.bytefit.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bytefit.model.avaliacoes;
public interface AvaliacaoRepository extends JpaRepository<avaliacoes , Long>{
    Optional<avaliacoes> findByIdDoUsuarioAndIdDaPublicacao(Long idDoUsuario , Long idDaPublicacao);
    Long countCurtiByIdDaPublicacao(Long idDaPublicacao);
    Long countNaoCurtiByIdDaPublicacao(Long idDaPublicacao);
    List<avaliacoes> findByIdDoPublicante(Long idDoPublicante);
    List<avaliacoes> findByIdDaPublicacao(Long idDaPublicacao);
}
