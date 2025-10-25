import java.util.Scanner;

public class ValidateInput {

    public static int readOption(Scanner sc, int min, int max) {
        while (true) {
            int value = sc.nextInt();
            if (value < min || value > max) {
                System.out.println("Invalid Input");
            }
            else {
                return value;
            }
        }
    }
}
