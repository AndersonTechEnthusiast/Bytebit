package com.example.bytefit.repository;
import com.example.bytefit.model.DOMINIO;
import com.example.bytefit.model.user;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<user , Long> {
    user findByEmail(String email); // findByEmail: busque pelo e-mail
    List<user> findByAcesso(DOMINIO acesso);
}
