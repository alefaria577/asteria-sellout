package br.com.asteria.sellout.config;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;

@Provider
public class CORSFilter implements ContainerRequestFilter, ContainerResponseFilter {

    /**
     * Filtro de RESPOSTA (Roda DEPOIS do @GET/@POST)
     */
    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) throws IOException {

        // --- ESTA É A CORREÇÃO ---
        // Se a requisição foi um OPTIONS, o filtro de REQUISIÇÃO (abaixo)
        // já cuidou de tudo. Não faça nada aqui para não duplicar cabeçalhos.
        if (requestContext.getMethod().equals("OPTIONS")) {
            return;
        }

        // Para todos os outros (GET, POST), adicione os cabeçalhos
        responseContext.getHeaders().add(
                "Access-Control-Allow-Origin", "http://localhost:5173");
        responseContext.getHeaders().add(
                "Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD");
        responseContext.getHeaders().add(
                "Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    /**
     * Filtro de REQUISIÇÃO (Roda ANTES do @GET/@POST)
     * Cuida da "pergunta" OPTIONS (Preflight)
     */
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {

        if (requestContext.getMethod().equals("OPTIONS")) {
            // Responde à "pergunta" OPTIONS com permissão total
            requestContext.abortWith(
                    Response.status(Response.Status.OK)
                            .header("Access-Control-Allow-Origin", "http://localhost:5173")
                            .header("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD")
                            .header("Access-Control-Allow-Headers", "Content-Type, Authorization")
                            .build());
        }
    }
}