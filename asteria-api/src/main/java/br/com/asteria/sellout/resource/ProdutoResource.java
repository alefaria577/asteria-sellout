package br.com.asteria.sellout.resource;

import br.com.asteria.sellout.dao.ProdutoDao;
import br.com.asteria.sellout.exception.EntidadeNaoEncontradaException;
import br.com.asteria.sellout.model.Produto;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;

@Path("produtos")
@Produces(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    // NÃO PRECISA MAIS DO CONSTRUTOR

    @GET
    public Response listar() {
        try {
            // Crie o DAO aqui dentro
            ProdutoDao dao = new ProdutoDao();
            List<Produto> lista = dao.listar();
            return Response.ok(lista).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return Response.serverError().entity("Falha ao listar produtos: " + e.getMessage()).build();
        }
    }

    @GET
    @Path("{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        try {
            ProdutoDao dao = new ProdutoDao();
            Produto produto = dao.pesquisar(id);
            return Response.ok(produto).build();

        } catch (EntidadeNaoEncontradaException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        } catch (SQLException e) {
            e.printStackTrace();
            return Response.serverError().entity("Falha ao buscar produto: " + e.getMessage()).build();
        }
    }
}