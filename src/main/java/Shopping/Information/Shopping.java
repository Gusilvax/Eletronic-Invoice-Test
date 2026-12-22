package Shopping.Information;

public class Shopping {



    private String[] Products = {"Asus VivoBook 15", "Carbon Z1", "Redragon Kumara K552", "Havit H2006D", "AOC Hero 24G2"};


    public String[] getProducts() {
        return Products;
    }

    public void showInformation() {
        System.out.println("Produtos:");

        for (int i = 0; i < Products.length; i++) {
            System.out.println((i + 1) + ". " + Products[i]);
        }
    }
}
