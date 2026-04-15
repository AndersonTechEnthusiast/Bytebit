package com.example.bytefit.model;
import com.example.bytefit.model.DOMINIO;
import jakarta.persistence.EnumType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class user {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique=true) // email como coluna única 
    private String email;
    private String senha;
    @Column(columnDefinition = "bytea")
    private byte[] foto;
    @Enumerated(EnumType.STRING)
    private DOMINIO acesso;
    private Long KB;
    private Long MB;
    private Long GB;
    private Long bytes;
    private String tipo;
    private String nome_da_foto;
    // construtor vazio (obrigatorio)
    public user(){}
    // constructor 
    public user(String nome , String email , String senha , byte[] foto , DOMINIO acesso, Long KB , Long MB , Long GB , Long bytes , String tipo , String nome_da_foto){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.foto = foto;
        this.acesso = acesso;
        this.KB = KB;
        this.MB = MB;
        this.GB = GB;
        this.bytes = bytes;
        this.tipo = tipo;
        this.nome_da_foto = nome_da_foto;
    }
    // getters e setters
    // getters
    public Long getId(){return this.id;}
    public String getNome(){return this.nome;}
    public String getEmail(){return this.email;}
    public String getSenha(){return this.senha;}
    public byte[] getFoto(){return this.foto;}
    public DOMINIO getAcesso(){return this.acesso;}
    public Long getKB(){return this.KB;}
    public Long getMB(){return this.MB;}
    public Long getGB(){return this.GB;}
    public Long getBytes(){return this.bytes;}
    public String getTipo(){return this.tipo;}
    public String getNomeDaFoto(){return this.nome_da_foto;}
    // setters
    public void setId(Long id){this.id = id;}
    public void setNome(String nome){this.nome = nome;}
    public void setEmail(String email){this.email = email;}
    public void setSenha(String senha){this.senha = senha;}
    public void setFoto(byte[] foto){this.foto = foto;}
    public void setAcesso(DOMINIO acesso){this.acesso = acesso;}
    public void setKB(Long KB){this.KB = KB;}
    public void setMB(Long MB){this.MB = MB;}
    public void setGB(Long GB){this.GB = GB;}
    public void setBytes(Long bytes){this.bytes = bytes;}
    public void setTipo(String tipo){this.tipo = tipo;}
    public void setNomeDaFoto(String nome_da_foto){this.nome_da_foto = nome_da_foto;}

}
