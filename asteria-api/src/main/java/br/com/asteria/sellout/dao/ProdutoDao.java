package br.com.asteria.sellout.dao;

import br.com.asteria.sellout.exception.EntidadeNaoEncontradaException;
import br.com.asteria.sellout.factory.ConnectionFactory;
import br.com.asteria.sellout.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao {

    // NÃO PRECISA MAIS DO CONSTRUTOR OU DO 'fecharConexao()'

    public List<Produto> listar() throws SQLException {
        // Crie as variáveis de conexão aqui dentro
        Connection conexao = null;
        PreparedStatement stm = null;
        ResultSet result = null;
        List<Produto> lista = new ArrayList<>();

        try {
            // 1. Abre a conexão
            conexao = ConnectionFactory.getConnection();
            stm = conexao.prepareStatement("SELECT * FROM PRODUTO");
            result = stm.executeQuery();

            while (result.next()) {
                Produto p = new Produto();
                p.setId(result.getLong("id_produto"));
                p.setIdIndustria(result.getLong("id_industria_fk"));
                p.setNomeProduto(result.getString("nome_produto"));
                p.setSku(result.getString("sku"));
                p.setCategoria(result.getString("categoria"));
                lista.add(p);
            }
        } finally {
            // 2. Fecha tudo, não importa o que aconteça
            if (result != null) result.close();
            if (stm != null) stm.close();
            if (conexao != null) conexao.close();
        }
        return lista;
    }

    public Produto pesquisar(long id) throws SQLException, EntidadeNaoEncontradaException {
        Connection conexao = null;
        PreparedStatement stm = null;
        ResultSet result = null;
        Produto p = null;

        try {
            conexao = ConnectionFactory.getConnection();
            stm = conexao.prepareStatement("SELECT * FROM PRODUTO WHERE id_produto = ?");
            stm.setLong(1, id);
            result = stm.executeQuery();

            if (!result.next()) {
                throw new EntidadeNaoEncontradaException("Produto com ID " + id + " não encontrado.");
            }

            p = new Produto();
            p.setId(result.getLong("id_produto"));
            p.setIdIndustria(result.getLong("id_industria_fk"));
            p.setNomeProduto(result.getString("nome_produto"));
            p.setSku(result.getString("sku"));
            p.setCategoria(result.getString("categoria"));

        } finally {
            if (result != null) result.close();
            if (stm != null) stm.close();
            if (conexao != null) conexao.close();
        }
        return p;
    }
}