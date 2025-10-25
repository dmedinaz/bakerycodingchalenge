import java.util.Scanner;

public class StockManager {

    private Scanner scanner = new Scanner(System.in);

    public void restock(ProductStock productStock) {
        System.out.println("Enter Product Name: ");
        String productName = scanner.next();
        System.out.println("Enter Quantity: ");
        int quantity = scanner.nextInt();

       productStock.addStock(productName, quantity);
    }
}
