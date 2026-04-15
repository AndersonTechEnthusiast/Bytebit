package com.example.bytefit.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import com.example.bytefit.model.DOMINIO;
@Entity
@Table(name="comentarios")
public class comentarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idDoUsuario;
    private Long idDaPublicacao;
    private Long idDoPublicante;
    @Column(columnDefinition = "TEXT")
    private String comentario;
    private DOMINIO acesso;
    private String nomeDoComentarista;

    public comentarios(){}

    public comentarios(Long idDoUsuario , Long idDaPublicacao , Long idDoPublicante , String comentario , DOMINIO acesso , String nomeDoComentarista){
        this.idDoUsuario = idDoUsuario;
        this.idDaPublicacao = idDaPublicacao;
        this.idDoPublicante = idDoPublicante;
        this.comentario = comentario;
        this.acesso = acesso;
        this.nomeDoComentarista = nomeDoComentarista;
    }

    // getters e setters
    public Long getId(){return this.id;}
    public Long getIdDoUsuario(){return this.idDoUsuario;}
    public Long getIdDoPublicante(){return this.idDoPublicante;}
    public Long getIdDaPublicacao(){return this.idDaPublicacao;}
    public String getComentario(){return this.comentario;}
    public DOMINIO getAcesso(){return this.acesso;}
    public String getNomeDoComentarista(){return this.nomeDoComentarista;}

    public void setIdDoUsuario(Long idDoUsuario){this.idDoUsuario = idDoUsuario;}
    public void setIdDoPublicante(Long idDoPublicante){this.idDoPublicante = idDoPublicante;}
    public void setIdDaPublicacao(Long idDaPublicacao){this.idDaPublicacao = idDaPublicacao;}
    public void setComentario(String comentario){this.comentario = comentario;}
    public void setAcesso(DOMINIO acesso){this.acesso = acesso;}
    public void setNomeDoComentarista(String nomeDoComentarista){this.nomeDoComentarista = nomeDoComentarista;}
}
