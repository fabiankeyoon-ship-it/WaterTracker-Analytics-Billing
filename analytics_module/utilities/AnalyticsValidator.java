package analytics_module.utilities;

import java.util.Scanner;

public class AnalyticsValidator {
    public static int readMenuChoice(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}