package com.example.bytefit.model;
import jakarta.persistence.*;

@Entity                          // diz ao JPA que essa classe é uma tabela no banco
@Table(name = "publicacao")      // define o nome da tabela no banco
public class publicacao {

    @Id                                                    // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // auto incremento (1, 2, 3...)
    private Long id;

    private String nome;               // nome do produto
    private String publicante;         // nome de quem publicou
    private String emailPublicante;    // email de quem publicou
    private Long idDoPublicante;       // id do usuário que publicou 
    private Long bom;                  // contador de avaliações boas
    private Long medio;                // contador de avaliações médias
    private Long ruim;                 // contador de avaliações ruins
    private Long capacidadeDeMemoria;  // capacidade em GB/TB
    private String marca;
    private String modelo;
    private String garantia;
    @Column(columnDefinition = "TEXT")
    private String descricao;          // descrição do produto
    private String sku;                // código único do produto
    private Long estoque;              // quantidade disponível
    private Double preco;              // preço do produto
    private String dataPublicacao;     // data que foi publicado
    private String categoria;          // categoria (SSD, HD, Pendrive...)
    private boolean publicado;         // se está visível na plataforma
    private String nomeDaInterface;    // interface (USB, PCIe, SATA...)
    private Long KB;
    private Long MB;
    private Long GB;
    private Long TB;
    private Long PB;
    private Long EB;
    private Long ZB;
    private Long YB;
    // construtor vazio obrigatório para o JPA funcionar
    public publicacao() {}

    // construtor completo para criar uma publicação já com todos os dados
    public publicacao(String nome, String publicante, String emailPublicante, Long idDoPublicante,
                      Long bom, Long medio, Long ruim, Long capacidadeDeMemoria, String descricao,
                      String sku, Long estoque, Double preco, String dataPublicacao,
                      String categoria, boolean publicado, String nomeDaInterface , String marca,
                      String modelo , String garantia ,Long KB,Long MB,Long GB,Long TB,Long PB,Long EB,Long ZB,Long YB) {
        this.nome = nome;
        this.publicante = publicante;
        this.emailPublicante = emailPublicante;
        this.idDoPublicante = idDoPublicante;
        this.bom = bom;
        this.medio = medio;
        this.ruim = ruim;
        this.capacidadeDeMemoria = capacidadeDeMemoria;
        this.descricao = descricao;
        this.sku = sku;
        this.estoque = estoque;
        this.preco = preco;
        this.dataPublicacao = dataPublicacao;
        this.categoria = categoria;
        this.publicado = publicado;
        this.nomeDaInterface = nomeDaInterface;
        this.marca = marca;
        this.modelo = modelo;
        this.garantia = garantia;
        this.KB = KB;
        this.MB = MB;
        this.GB = GB;
        this.TB = TB;
        this.PB = PB;
        this.EB = EB;
        this.ZB = ZB;
        this.YB = YB;
    }

    // getters — métodos para LER os valores dos campos privados
    public Long getId() { return this.id; }
    public String getNome() { return this.nome; }
    public String getPublicante() { return this.publicante; }
    public String getEmailPublicante() { return this.emailPublicante; }
    public Long getIdDoPublicante() { return this.idDoPublicante; }
    public Long getBom() { return this.bom; }
    public Long getMedio() { return this.medio; }
    public Long getRuim() { return this.ruim; }
    public Long getCapacidadeDeMemoria() { return this.capacidadeDeMemoria; }
    public String getDescricao() { return this.descricao; }
    public String getSku() { return this.sku; }
    public Long getEstoque() { return this.estoque; }
    public Double getPreco() { return this.preco; }
    public String getDataPublicacao() { return this.dataPublicacao; }
    public String getCategoria() { return this.categoria; }
    public boolean getPublicado() { return this.publicado; }
    public String getNomeDaInterface() { return this.nomeDaInterface; }
    public String getMarca(){ return this.marca;}
    public String getModelo(){ return this.modelo;}
    public String getGarantia(){ return this.garantia;}
    public Long getKB(){return this.KB;}
    public Long getMB(){return this.MB;}
    public Long getGB(){return this.GB;}
    public Long getTB(){return this.TB;}
    public Long getPB(){return this.PB;}
    public Long getEB(){return this.EB;}
    public Long getZB(){return this.ZB;}
    public Long getYB(){return this.YB;}

    // setters — métodos para ESCREVER/ALTERAR os valores dos campos privados
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPublicante(String publicante) { this.publicante = publicante; }
    public void setEmailPublicante(String emailPublicante) { this.emailPublicante = emailPublicante; }
    public void setIdDoPublicante(Long idDoPublicante) { this.idDoPublicante = idDoPublicante; }
    public void setBom(Long bom) { this.bom = bom; }
    public void setMedio(Long medio) { this.medio = medio; }
    public void setRuim(Long ruim) { this.ruim = ruim; }
    public void setCapacidadeDeMemoria(Long capacidadeDeMemoria) { this.capacidadeDeMemoria = capacidadeDeMemoria; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setSku(String sku) { this.sku = sku; }
    public void setEstoque(Long estoque) { this.estoque = estoque; }
    public void setPreco(Double preco) { this.preco = preco; }
    public void setDataPublicacao(String dataPublicacao) { this.dataPublicacao = dataPublicacao; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setPublicado(boolean publicado) { this.publicado = publicado; }
    public void setNomeDaInterface(String nomeDaInterface) { this.nomeDaInterface = nomeDaInterface; }
    public void setMarca(String marca){this.marca = marca;}
    public void setModelo(String modelo){this.modelo = modelo;}
    public void setGarantia(String garantia){this.garantia = garantia;}
    public void setKB(Long KB){this.KB = KB;}
    public void setMB(Long MB){this.MB = MB;}
    public void setGB(Long GB){this.GB = GB;}
    public void setTB(Long TB){this.TB = TB;}
    public void setPB(Long PB){this.PB = PB;}
    public void setEB(Long EB){this.EB = EB;}
    public void setZB(Long ZB){this.ZB = ZB;}
    public void setYB(Long YB){this.YB = YB;}

}