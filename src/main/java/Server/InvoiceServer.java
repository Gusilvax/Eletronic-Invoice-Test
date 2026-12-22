package Server;

import Shopping.Information.Invoice;
import Shopping.Information.Shopping;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class InvoiceServer {

    private final Invoice invoice;
    private final Shopping shopping;

    public InvoiceServer(Invoice invoice, Shopping shopping) {
        this.invoice = invoice;
        this.shopping = shopping;
    }

    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);

        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();

            switch (path) {
                case "/" -> serveResource(exchange, "/static/index.html", "text/html; charset=UTF-8");
                case "/styles.css" -> serveResource(exchange, "/static/styles.css", "text/css; charset=UTF-8");
                case "/script.js" -> serveResource(exchange, "/static/script.js", "text/javascript; charset=UTF-8");
                case "/api/invoice" -> send(exchange, 200, "application/json; charset=UTF-8",
                        invoiceJson().getBytes(StandardCharsets.UTF_8));
                default -> send(exchange, 404, "text/plain; charset=UTF-8",
                        "Pagina nao encontrada".getBytes(StandardCharsets.UTF_8));
            }
        });

        server.setExecutor(null);
        server.start();

        System.out.println();
        System.out.println("Servidor iniciado em http://localhost:8080");
        System.out.println("Abra esse endereco no navegador. Para parar, aperte o botao de stop do IntelliJ.");
    }

    private void serveResource(HttpExchange exchange, String resourcePath, String contentType) throws IOException {
        try (InputStream input = InvoiceServer.class.getResourceAsStream(resourcePath)) {
            if (input == null) {
                send(exchange, 500, "text/plain; charset=UTF-8",
                        ("Arquivo nao encontrado: " + resourcePath).getBytes(StandardCharsets.UTF_8));
                return;
            }

            send(exchange, 200, contentType, input.readAllBytes());
        }
    }

    private void send(HttpExchange exchange, int status, String contentType, byte[] body) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, body.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        }
    }

    private String invoiceJson() {
        StringBuilder json = new StringBuilder();

        json.append("{");
        json.append("\"fullName\": \"").append(escapeJson(invoice.getFullname())).append("\",");
        json.append("\"city\": \"").append(escapeJson(invoice.getCidade())).append("\",");
        json.append("\"cpf\": \"").append(escapeJson(invoice.getCPF())).append("\",");
        json.append("\"purchaseNumber\": \"").append(escapeJson(invoice.getPurshaseNumber())).append("\",");
        json.append("\"issuedBy\": \"").append(escapeJson(invoice.getIssuedBy())).append("\",");
        json.append("\"storeName\": \"").append(escapeJson(invoice.getStoreName())).append("\",");
        json.append("\"dateIssue\": \"").append(escapeJson(invoice.getDateIssue())).append("\",");
        json.append("\"purchaseValue\": \"").append(escapeJson(invoice.getPurchaseValue())).append("\",");
        json.append("\"typePayment\": \"").append(escapeJson(invoice.getTypePaynment())).append("\",");
        json.append("\"products\": [");

        String[] products = shopping.getProducts();

        for (int i = 0; i < products.length; i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append("\"").append(escapeJson(products[i])).append("\"");
        }

        json.append("]}");

        return json.toString();
    }

    private String escapeJson(String value) {
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
