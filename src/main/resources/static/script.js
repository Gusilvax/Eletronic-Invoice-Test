async function loadInvoice() {
    const error = document.getElementById("error");

    try {
        const response = await fetch("/api/invoice");

        if (!response.ok) {
            throw new Error("Resposta nao OK: " + response.status);
        }

        const invoice = await response.json();

        document.getElementById("store-name").textContent = invoice.storeName;
        document.getElementById("issued-by").textContent = invoice.issuedBy;
        document.getElementById("purchase-number").textContent = invoice.purchaseNumber;
        document.getElementById("date-issue").textContent = invoice.dateIssue;
        document.getElementById("full-name").textContent = invoice.fullName;
        document.getElementById("cpf").textContent = invoice.cpf;
        document.getElementById("city").textContent = invoice.city;
        document.getElementById("type-payment").textContent = invoice.typePayment;
        document.getElementById("purchase-value").textContent = invoice.purchaseValue;
        document.getElementById("items-count").textContent = invoice.products.length + " itens";

        const productsList = document.getElementById("products");
        productsList.replaceChildren();

        for (let i = 0; i < invoice.products.length; i++) {
            const item = document.createElement("li");
            item.textContent = invoice.products[i];
            productsList.appendChild(item);
        }
    } catch (loadError) {
        console.error(loadError);
        error.hidden = false;
    }
}

document.getElementById("print-button").addEventListener("click", function () {
    window.print();
});

loadInvoice();
