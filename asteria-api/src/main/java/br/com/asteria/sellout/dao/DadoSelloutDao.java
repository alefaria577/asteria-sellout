package br.com.asteria.sellout.dao;

import br.com.asteria.sellout.factory.ConnectionFactory;
import br.com.asteria.sellout.model.DadoSellout;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DadoSelloutDao {

    // NÃO PRECISA MAIS DO CONSTRUTOR OU DO 'fecharConexao()'

    public void cadastrar(DadoSellout dado) throws SQLException {
        Connection conexao = null;
        PreparedStatement stm = null;
        ResultSet generatedKeys = null;

        String sql = "INSERT INTO DADO_SELLOUT " +
                "(id_sellout, id_varejista_fk, id_produto_fk, quantidade_vendida, valor_total_venda, data_venda, metodo_coleta) " +
                "VALUES (SEQ_DADO_SELLOUT.NEXTVAL, ?, ?, ?, ?, ?, ?)";

        try {
            conexao = ConnectionFactory.getConnection();
            stm = conexao.prepareStatement(sql, new String[]{"id_sellout"});

            stm.setLong(1, dado.getIdVarejista());
            stm.setLong(2, dado.getIdProduto());
            stm.setInt(3, dado.getQuantidadeVendida());

            if (dado.getValorTotalVenda() != null) {
                stm.setDouble(4, dado.getValorTotalVenda());
            } else {
                stm.setNull(4, Types.DECIMAL);
            }

            stm.setDate(5, Date.valueOf(dado.getDataVenda()));
            stm.setString(6, dado.getMetodoColeta());
            stm.executeUpdate();

            generatedKeys = stm.getGeneratedKeys();
            if (generatedKeys.next()) {
                dado.setId(generatedKeys.getLong(1));
            }
        } finally {
            if (generatedKeys != null) generatedKeys.close();
            if (stm != null) stm.close();
            if (conexao != null) conexao.close();
        }
    }

    public List<DadoSellout> listar() throws SQLException {
        Connection conexao = null;
        PreparedStatement stm = null;
        ResultSet result = null;
        List<DadoSellout> lista = new ArrayList<>();

        String sql = "SELECT * FROM DADO_SELLOUT ORDER BY data_venda DESC";

        try {
            conexao = ConnectionFactory.getConnection();
            stm = conexao.prepareStatement(sql);
            result = stm.executeQuery();

            while (result.next()) {
                DadoSellout d = new DadoSellout();
                d.setId(result.getLong("id_sellout"));
                d.setIdVarejista(result.getLong("id_varejista_fk"));
                d.setIdProduto(result.getLong("id_produto_fk"));
                d.setQuantidadeVendida(result.getInt("quantidade_vendida"));
                d.setValorTotalVenda(result.getDouble("valor_total_venda"));
                d.setDataVenda(result.getDate("data_venda").toLocalDate());
                d.setMetodoColeta(result.getString("metodo_coleta"));
                d.setDataRegistro(result.getTimestamp("data_registro").toLocalDateTime());
                lista.add(d);
            }
        } finally {
            if (result != null) result.close();
            if (stm != null) stm.close();
            if (conexao != null) conexao.close();
        }
        return lista;
    }
}