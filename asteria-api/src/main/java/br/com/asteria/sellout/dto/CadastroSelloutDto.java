package br.com.asteria.sellout.dto;

import java.time.LocalDate;

public class CadastroSelloutDto {

    private Long idVarejista; // Precisamos saber QUEM está reportando a venda.

    private Long idProduto;
    private int quantidadeVendida;
    private Double valorTotalVenda; // Opcional
    private LocalDate dataVenda;

    // Getters e Setters para o novo campo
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
}