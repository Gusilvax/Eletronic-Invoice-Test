package Main;

import Shopping.Information.Invoice;
import Shopping.Information.Shopping;

public class Main {
    public static void main(String[] args) {

        Invoice invoice = new Invoice();
        Shopping shopping = new Shopping();


        System.out.println("==== Nota Fiscal ====");
        invoice.showInformation();
        System.out.println();
        System.out.println("==== Itens Comprados ====");
        shopping.showInformation();

    }
}
