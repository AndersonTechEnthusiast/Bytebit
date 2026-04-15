package com.example.bytefit.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="favoritos")
public class favoritos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long idDoUsuario;
    private Long idDoPublicante;
    private Long idDaPublicacao;
    private String DataDoSalvamento;

    public favoritos(){}

    public favoritos(Long idDoUsuario , Long idDoPublicante , Long idDaPublicacao , String DataDoSalvamento)
    {
        this.idDoUsuario = idDoUsuario;
        this.idDoPublicante = idDoPublicante;
        this.idDaPublicacao = idDaPublicacao;
        this.DataDoSalvamento = DataDoSalvamento;
    }

    // getters e setters
    public Long getId(){return this.id;}
    public Long getIdDoUsuario(){return this.idDoUsuario;}
    public Long getIdDoPublicante(){return this.idDoPublicante;}
    public Long getIdDaPublicacao(){return this.idDaPublicacao;}
    public String getDataDoSalvamento(){return this.DataDoSalvamento;}

    public void setIdDoUsuario(Long idDoUsuario){this.idDoUsuario = idDoUsuario;}
    public void setIdDoPublicante(Long idDoPublicante){this.idDoPublicante = idDoPublicante;}
    public void setIdDaPublicacao(Long idDaPublicacao){this.idDaPublicacao = idDaPublicacao;}
    public void setDataDoSalvamento(String DataDoSalvamento){this.DataDoSalvamento = DataDoSalvamento;}
}
