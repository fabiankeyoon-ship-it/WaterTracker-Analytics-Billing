package billing_module.view;

import billing_module.entity.WaterBill;
import billing_module.entity.WaterTariff;
import billing_module.utilities.BillingValidator;
import java.util.List;
import java.util.Scanner;

public class BillingView {
    private Scanner scanner;

    public BillingView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int showMenu() {
        System.out.println("\n=== Tariff & Billing Configuration ===");
        System.out.println("1. View Air Selangor Tariff Details");
        System.out.println("2. Generate Monthly Water Bill");
        System.out.println("3. View Bill History & Mark Paid");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select option: ");
        return BillingValidator.readInt(scanner);
    }

    public double promptLitresInput() {
        System.out.print("Enter water volume in Litres (or 0 to use recorded usage): ");
        return BillingValidator.readDouble(scanner);
    }

    public String promptBillIdToPay() {
        System.out.print("Enter Bill ID to mark as PAID (or press Enter to skip): ");
        return scanner.nextLine().trim();
    }

    public void displayTariff(WaterTariff tariff) {
        System.out.println("\n--- Active Water Tariff ---");
        System.out.println("Code              : " + tariff.getTariffCode() + " (" + tariff.getProviderName() + ")");
        System.out.printf("Tier 1 (0-20 m3)  : RM %.2f / m3%n", tariff.getTier1Rate());
        System.out.printf("Tier 2 (20-35 m3) : RM %.2f / m3%n", tariff.getTier2Rate());
        System.out.printf("Tier 3 (>35 m3)   : RM %.2f / m3%n", tariff.getTier3Rate());
        System.out.printf("Minimum Charge    : RM %.2f%n", tariff.getMinimumCharge());
    }

    public void displayBill(WaterBill bill) {
        System.out.println("\n========== WATER BILL STATEMENT ==========");
        System.out.println("Bill ID       : " + bill.getBillId());
        System.out.println("Household     : " + bill.getHouseholdName());
        System.out.println("Period        : " + bill.getBillingPeriod() + " (" + bill.getIssueDate() + ")");
        System.out.printf("Consumption   : %.3f m3%n", bill.getTotalCubicMeters());
        System.out.printf("Total Payable : RM %.2f%n", bill.getTotalAmountPayable());
        System.out.println("Status        : " + bill.getStatus());
        System.out.println("==========================================");
    }

    public void displayBillHistory(List<WaterBill> history) {
        System.out.println("\n--- Water Bill History ---");
        if (history.isEmpty()) {
            System.out.println("No bills generated yet.");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            System.out.println(history.get(i).toString());
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}