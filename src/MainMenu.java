import java.util.Scanner;

public class MainMenu {

    private DayOrders dayOrders;
    private ProductStock productStock;

    private Scanner sc;
    private boolean exit;

    public MainMenu() {
        this.dayOrders = new DayOrders();
        this.productStock = new ProductStock();
        this.sc = new Scanner(System.in);
        this.exit = false;
    }

    public void showMenu(){
        while (!exit){
            System.out.println("Welcome to the Bakery!");
            System.out.println("What would you like to do?");
            System.out.println("(1) New Order");
            System.out.println("(2) Restock");
            System.out.println("(3) Close Day");
            System.out.println("(4) Exit");

            int choice = ValidateInput.readOption(sc,1,4);
            switch (choice) {
                case 1:
                    OrderMenu orderMenu = new OrderMenu();
                    orderMenu.startOrder(productStock, dayOrders);
                    break;
                case 2:
                    StockManager stockManager = new StockManager();
                    stockManager.restock(productStock);
                    break;
                case 3:
                    dayOrders.generateReport();
                    break;
                case 4:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice");
                }
            }

        }
}
