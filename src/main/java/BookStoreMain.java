import java.time.LocalDate;
import java.util.ArrayList;

public class BookStoreMain {
    public static void main(String[] args) {
        //create a bookStore object and instantiate
        ArrayList<Invoice> invoices;
        BookStore b1 = new BookStore(invoices);

        //create a customer who can then buy books
        Customer customer1 = new Customer(String name, String phone, String emailAddress);
        Customer customer2 = new Customer(String name, String phone, String emailAddress);

        //customer1 places an order to purchase a book
        Stock stock1 = new Stock(String bookName, String author, double price);
        Stock stock2 = new Stock(String bookName, String author, double price);

        //placing the order ****
        Order order1 = new Order(customer1, stock1);
        Order order2 = new Order(customer2, stock2);

        //determine the shipping date
        Shipping shipping1 = new Shipping();

        //calculate the shipping cost to send the order



        //create an invoice ****

        //add the invoices to a list so that we can search for an invoice ****

        //a repeat with another customer, order, etc...


        //determine the shipping date


        //calculate the shipping cost to send the order


        //create an invoice


        //add the invoices to a list so that we can search for an invoice


        //search for order
    }
}

