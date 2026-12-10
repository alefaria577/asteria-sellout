package br.com.asteria.sellout.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DadoSellout {

    private Long id;
    private Long idVarejista; // Chave estrangeira
    private Long idProduto; // Chave estrangeira

    private int quantidadeVendida;
    private Double valorTotalVenda; // Usamos Double como na aula (para DECIMAL)
    private LocalDate dataVenda;
    private String metodoColeta; // "FORMULARIO_WEB" ou "API_AUTOMATICA"
    private LocalDateTime dataRegistro;


    public DadoSellout() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdVarejista() {
        return idVarejista;
    }

    public void setIdVarejista(Long idVarejista) {
        this.idVarejista = idVarejista;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public int getQuantidadeVendida() {
        return quantidadeVendida;
    }

    public void setQuantidadeVendida(int quantidadeVendida) {
        this.quantidadeVendida = quantidadeVendida;
    }

    public Double getValorTotalVenda() {
        return valorTotalVenda;
    }

    public void setValorTotalVenda(Double valorTotalVenda) {
        this.valorTotalVenda = valorTotalVenda;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public String getMetodoColeta() {
        return metodoColeta;
    }

    public void setMetodoColeta(String metodoColeta) {
        this.metodoColeta = metodoColeta;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }
}