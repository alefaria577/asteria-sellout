package br.com.asteria.sellout.model;

public class Produto {

    private Long id;
    private Long idIndustria; // Chave estrangeira
    private String nomeProduto;
    private String sku;
    private String categoria;


    public Produto() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdIndustria() {
        return idIndustria;
    }

    public void setIdIndustria(Long idIndustria) {
        this.idIndustria = idIndustria;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}