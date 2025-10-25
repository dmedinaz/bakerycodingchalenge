import java.util.Scanner;

public class OrderMenu {

    private Scanner sc;

    public OrderMenu() {
        this.sc = new Scanner(System.in);
    }

    public void startOrder(ProductStock productStock, DayOrders dayOrders) {
        Order order = new Order();

        System.out.println("What is your name?");
        String name = sc.nextLine();
        System.out.println("What time is it (0-23):");
        int time = sc.nextInt();
        sc.nextLine();

        boolean ordering = true;
        while (ordering) {
            showMenu();
            System.out.println("Which product number would you like to order? (Enter 0 to exit)");
            int productNumber = ValidateInput.readOption(sc, 0, 4);

            if (productNumber == 0) {
                System.out.println("Exiting order process.");
                break;
            }

            System.out.println("How many would you like?");
            int amount = ValidateInput.readOption(sc, 1, 100);

            switch (productNumber) {
                case 1:
                    Product stroopwafel = productStock.getProduct("Stroopwafel");
                    order.addProduct(stroopwafel, amount);
                    System.out.println("You have ordered " + amount + " Stroopwafel(s)");
                    break;
                case 2:
                    Product krantjebrood = productStock.getProduct("Krantjebrood");
                    order.addProduct(krantjebrood, amount);
                    System.out.println("You have ordered " + amount + " Krantjebrood(s)");
                    break;
                case 3:
                    Product koffie = productStock.getProduct("Koffie");
                    order.addProduct(koffie, amount);
                    System.out.println("You have ordered " + amount + " Koffie(s)");
                    break;
                case 4:
                    Product croissant = productStock.getProduct("Croissant");
                    order.addProduct(croissant, amount);
                    System.out.println("You have ordered " + amount + " Croissant(s)");
                    break;
                default:
                    System.out.println("This product does not exist.");
                    continue; // skip asking to order more
            }

            System.out.println("Would you like to order another product? (yes/no)");
            sc.nextLine();
            String more = sc.nextLine().trim().toLowerCase();

            if (!more.equals("yes")) {
                ordering = false;
                System.out.println("Thank you for your order, " + name + "!");

                // Print combos if any and total price
                order.calculateCombosAndFinalPrice(time);

                // Add order to day's orders
                OrderWithTime dayOrder = new OrderWithTime(order, time);
                dayOrders.addOrder(dayOrder);

            }
        }
    }

    public void showMenu() {
        System.out.println("This is our menu:");
        System.out.println("(1) Stroopwafel");
        System.out.println("(2) Krantjebrood");
        System.out.println("(3) Koffie");
        System.out.println("(4) Croissant");
        System.out.println("(0) Exit");
    }
}
