package Object;
import java.lang.*;

class OutOfStockException extends Exception{
    public OutOfStockException (String message){
        super(message);
    }
}
class AvailableStock {
    static int availablestocks = 10;
    static void calculateStock (int requiredStock) throws OutOfStockException{
    if (availablestocks < requiredStock ){
        throw new OutOfStockException("out of stock");
    }
    else {
        int updateStock = availablestocks - requiredStock;
        System.out.println("Updated stack: " + updateStock);
        System.out.println("Order confirmed.");
        availablestocks=updateStock;
    }
    }

    public static void main(String[] args) {
        try{
            calculateStock(4);
            calculateStock(9);
        } catch (OutOfStockException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }




}


