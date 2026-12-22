package Shopping.Information;

public class Invoice {

    String Fullname = "Gustavo Souza Silva";
    String Cidade = "São Bernardo do Campo";
    String CPF = "***.***.**8-00";
    String PurshaseNumber = "12.345.678";
    String IssuedBy = "12.345.678/0001-00";
    String StoreName = "Mussetti Store";
    String DateIssue = "01/01/2027";
    String PurchaseValue = "R$ 15.500,00";
    String TypePaynment = "PIX";

    public void showInformation() {

        System.out.println("Nota fical teste");

        System.out.println("Name: " + Fullname);

        System.out.println("CPF: " + CPF);

        System.out.println(Cidade);
        System.out.println("================");
        System.out.println("Numero da compra: " + PurshaseNumber);

        System.out.println("CNPJ: " + IssuedBy);
        System.out.println("Store Name: " + StoreName);
        System.out.println("Data da venda: " + DateIssue);
        System.out.println("===============");
        System.out.println("Valor da compra: " + PurchaseValue);
        System.out.println("===============");
        System.out.println("Forma de pagamento: " + TypePaynment);
        System.out.println("===============");


    }

    public String getFullname() {
        return Fullname;
    }

    public String getCidade() {
        return Cidade;
    }

    public String getCPF() {
        return CPF;
    }

    public String getPurshaseNumber() {
        return PurshaseNumber;
    }

    public String getIssuedBy() {
        return IssuedBy;
    }

    public String getStoreName() {
        return StoreName;
    }

    public String getDateIssue() {
        return DateIssue;
    }

    public String getPurchaseValue() {
        return PurchaseValue;
    }

    public String getTypePaynment() {
        return TypePaynment;
    }


}
