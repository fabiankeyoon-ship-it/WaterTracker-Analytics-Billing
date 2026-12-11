package billing_module.utilities;

import java.util.Scanner;

public class BillingValidator {
    public static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static double readDouble(Scanner scanner) {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    public static boolean isValidLitres(double litres) {
        return litres >= 0.0;
    }
}