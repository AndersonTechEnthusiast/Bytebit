package com.example.bytefit.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="atividade")
public class atividade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String atividade;

    public atividade(){}

    public atividade(String atividade){
        this.atividade = atividade;
    }

    // setters e getters
    public Long getId(){return this.id;}
    public String getAtividade(){return this.atividade;}

    public void setAtividade(String atividade){this.atividade = atividade;}
}
