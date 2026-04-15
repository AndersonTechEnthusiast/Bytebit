package com.example.bytefit.model;

import jakarta.persistence.*;

@Entity
@Table(name = "imagem_publicacao")
public class imagemPublicacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "bytea")
    private byte[] imagem;

    private Long idPublicacao;

    public imagemPublicacao() {}

    public Long getId() { return this.id; }
    public byte[] getImagem() { return this.imagem; }
    public Long getPublicacao() { return this.idPublicacao; }

    public void setId(Long id) { this.id = id; }
    public void setImagem(byte[] imagem) { this.imagem = imagem; }
    public void setPublicacao(Long publicacao) { this.idPublicacao = publicacao; }
}