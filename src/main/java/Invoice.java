public class Invoice {
    //attributes
    private String invoiceNbr;
    private Stock book;
    private Shipping shipOrder;
    private double totalCost;

    //complete the constructor
    public Invoice(String invoiceNbr, Stock stock, Shipping shipOrder) {
        this.invoiceNbr = invoiceNbr;
        book = stock;
        this.shipOrder = shipOrder;
    }

    //complete the getter()
    public String getInvoiceNbr() {
        return invoiceNbr;
    }

    //complete the totalCost for a shipping order
    public double invoice() {
        double bookPrice = book.getPrice();
        double shipCost = shipOrder.getShipCost();
        totalCost = bookPrice + shipCost;
        return totalCost;
    }
}
