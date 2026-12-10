package br.com.asteria.sellout.resource;

import br.com.asteria.sellout.dao.DadoSelloutDao;
import br.com.asteria.sellout.dto.CadastroSelloutDto;
import br.com.asteria.sellout.model.DadoSellout;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Path("dados-sellout")
public class DadoSelloutResource {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response cadastrarSellout(CadastroSelloutDto dto) {
        try {
            DadoSelloutDao dao = new DadoSelloutDao();

            DadoSellout dado = new DadoSellout();
            dado.setIdVarejista(dto.getIdVarejista());
            dado.setIdProduto(dto.getIdProduto());
            dado.setQuantidadeVendida(dto.getQuantidadeVendida());
            dado.setValorTotalVenda(dto.getValorTotalVenda());
            dado.setMetodoColeta("FORMULARIO_WEB");

            if (dto.getDataVenda() == null) {
                dado.setDataVenda(LocalDate.now());
            } else {
                dado.setDataVenda(dto.getDataVenda());
            }

            dao.cadastrar(dado);
            return Response.status(Response.Status.CREATED).entity(dado).build();

        } catch (SQLException e) {
            e.printStackTrace();
            return Response.serverError().entity("Falha ao cadastrar no banco: " + e.getMessage()).build();
        }
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarSellouts() {
        try {
            DadoSelloutDao dao = new DadoSelloutDao();
            List<DadoSellout> lista = dao.listar();
            return Response.ok(lista).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return Response.serverError().entity("Falha ao listar sellouts: " + e.getMessage()).build();
        }
    }
}