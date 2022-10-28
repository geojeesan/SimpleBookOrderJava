public class Order {
    //attributes
    private Customer customer;
    private Stock book;

    public Order(Customer customer, Stock stock) {
        //complete the constructor
        this.customer = customer;
        book = stock;
    }

    //complete the getters()
    public Customer getCustomer() {
        return customer;
    }

    public Stock getStock() {
        return book;
    }
}
