//import to be included
import java.time.LocalDate;

public class Shipping {
    //attributes
    private Order order;
    private LocalDate shipDate;
    private double shipCost;
    public static int countUrgent;

    //constructor
    public Shipping(Order order, LocalDate shipDate) {
        this.order = order;
        this.shipDate = shipDate;
    }

    //getters
    public LocalDate getShipDate() {
        return shipDate;
    }
    public double getShipCost() {
        return shipCost;
    }

    //setter
    public void setShipCost(double shipCost) {
        this.shipCost = shipCost;
    }

    //calcShipCost
    public double calcShipCost(boolean isUrgent){
        if (isUrgent == true){
            setShipCost(5.45);
            countUrgent++;
        } else {
            setShipCost(3.95);
        }
        return(getShipCost());
    }
}
