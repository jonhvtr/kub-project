package com.jonhvtr.kub;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.logging.Logger;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private Main() {
    }

    static void main() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

        server.createContext("/", new HelloHandler());
        server.setExecutor(null);
        server.start();

        LOGGER.info("Server is running in localhost:" + server.getAddress().getPort());
    }

    static class HelloHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String name = System.getenv("NAME");
            String age = System.getenv("AGE");
            String response = String.format("<h1>Hello, I'm %s. I'm %s.</h1>", name, age);

            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length());

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            } catch (FileNotFoundException e) {
                throw new FileNotFoundException(e.getMessage());
            }
        }
    }

}
