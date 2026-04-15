package com.example.bytefit.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "avaliacoes")
public class avaliacoes {
    @Id                                                    // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // auto incremento (1, 2, 3...)
    private Long id;

    private Long idDaPublicacao;
    private Long idDoPublicante;
    private Long idDoUsuario;
    private int Curti;
    private int NaoCurti;
    private String DataDaAvaliacao;

    public avaliacoes(){}

    public avaliacoes(Long idDaPublicacao , Long idDoPublicante , Long idDoUsuario , int Curti , int NaoCurti , String DataDaAvaliacao)
    {
        this.idDaPublicacao = idDaPublicacao;
        this.idDoPublicante = idDoPublicante;
        this.idDoUsuario = idDoUsuario;
        this.Curti = Curti;
        this.NaoCurti = NaoCurti;
        this.DataDaAvaliacao = DataDaAvaliacao;
    }

    // getters e setters
    public Long getId(){return this.id;}
    public Long getIdDaPublicacao(){return this.idDaPublicacao;}
    public Long getIdDoPublicante(){return this.idDoPublicante;}
    public Long getIdDoUsuario(){return this.idDoUsuario;}
    public int getCurti(){return this.Curti;}
    public int getNaoCurti(){return this.NaoCurti;}
    public String getDataDaPublicacao(){return this.DataDaAvaliacao;}
    
    public void setId(Long id){this.id = id;}
    public void setIdDaPublicacao(Long idDaPublicacao){this.idDaPublicacao = idDaPublicacao;}
    public void setIdDoPublicante(Long idDoPublicante){this.idDoPublicante = idDoPublicante;}
    public void setIdDoUsuario(Long idDoUsuario){this.idDoUsuario = idDoUsuario;}
    public void setCurti(int Curti){this.Curti = Curti;}
    public void setNaoCurti(int NaoCurti){this.NaoCurti = NaoCurti;}
    public void setDataDaAvaliacao(String DataDaAvaliacao){this.DataDaAvaliacao = DataDaAvaliacao;}   
}
