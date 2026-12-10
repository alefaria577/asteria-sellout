package br.com.asteria.sellout;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;


public class Main {

    public static final String BASE_URI = "http://localhost:8080/";


    public static HttpServer startServer() {


        final ResourceConfig rc = new ResourceConfig().packages("br.com.asteria.sellout");

        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }


    public static void main(String[] args) throws IOException {
        final HttpServer server = startServer();

        System.out.println(String.format("Projeto Astéria API rodando!! "));
        System.out.println(String.format("Endpoints disponíveis em %s", BASE_URI));
        System.out.println("Pressione Enter para parar o servidor...");

        System.in.read();
        server.shutdownNow();
    }
}