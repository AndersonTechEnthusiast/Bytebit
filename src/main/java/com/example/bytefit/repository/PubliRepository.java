package com.example.bytefit.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bytefit.model.publicacao;
// JpaRepository<model , Tipo_do_Id(Long)>
public interface PubliRepository extends JpaRepository<publicacao , Long>{
    List<publicacao> findByIdDoPublicante(Long id_do_publicante); // para puxar todas as publicacoes
    boolean existsBySkuAndIdDoPublicante(String sku , Long id_do_publicante); // retorna (true ou false) se existir , evita produtos duplicados do mesmo publicante
    Long countByIdDoPublicante(Long id_do_publicante); // conta todas as publicações do publicante
    Long countByIdDoPublicanteAndCategoria(Long id_do_publicante , String categoria); // conta apenas as publicacões de uma certa categoria
    List<publicacao> findPrecoByIdDoPublicante(Long id_do_publicante); // OBSERVAÇÃO O (FIND) BUSCA TODOS OS DADOS DO BANCO DE DADOS POR ISSO UTILIZE <PUBLICACAO> E NO CONTROLLER USE A LOGICA PARA ACESSAR ESSA LISTA PARA ACESSAR OS PREÇOS | encontre (find) preco pelo (by) id do publicante
    List<publicacao> findPrecoByIdDoPublicanteAndCategoria(Long id_do_publicante , String categoria); // OBSERVAÇÃO O (FIND) BUSCA TODOS OS DADOS DO BANCO DE DADOS POR ISSO UTILIZE <PUBLICACAO> E NO CONTROLLER USE A LOGICA PARA ACESSAR ESSA LISTA PARA ACESSAR OS PREÇOS | encontre (find) preco pelo (by) id do publicante e da categoria | preco de um produto especifico postado por um publicante em especifico
    List<publicacao> findPrecoByCategoria(String categoria);
    // Long countByCategoria(String categoria);
    List<publicacao> findByCategoria(String categoria);
}