package Main;

import Server.InvoiceServer;
import Shopping.Information.Invoice;
import Shopping.Information.Shopping;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        Invoice invoice = new Invoice();
        Shopping shopping = new Shopping();


        System.out.println("==== Nota Fiscal ====");
        invoice.showInformation();
        System.out.println();
        System.out.println("==== Itens Comprados ====");
        shopping.showInformation();

        InvoiceServer server = new InvoiceServer(invoice, shopping);
        server.start();

    }
}
