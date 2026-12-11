package billing_module.controller;

import Household_Fixture_Usage.service.UsageService;
import billing_module.entity.WaterBill;
import billing_module.service.BillingService;
import billing_module.utilities.BillingValidator;
import billing_module.view.BillingView;

public class BillingController {
    private static BillingController instance;

    private BillingService billingService;
    private BillingView billingView;
    private UsageService usageService;

    private BillingController(BillingService billingService,
                              BillingView billingView,
                              UsageService usageService) {
        this.billingService = billingService;
        this.billingView = billingView;
        this.usageService = usageService;
    }

    public static BillingController getInstance(BillingService billingService,
                                                BillingView billingView,
                                                UsageService usageService) {
        if (instance == null) {
            instance = new BillingController(billingService, billingView, usageService);
        }
        return instance;
    }

    public void run(String householdName) {
        boolean running = true;
        while (running) {
            int choice = billingView.showMenu();

            if (choice == 1) {
                billingView.displayTariff(billingService.getActiveTariff());
            } else if (choice == 2) {
                double recordedUsage = usageService.getTotalUsage();
                billingView.showMessage(String.format("Recorded Household Usage : %.1f L", recordedUsage));
                double litres = billingView.promptLitresInput();

                if (litres == 0.0) {
                    litres = recordedUsage;
                }

                if (BillingValidator.isValidLitres(litres) && litres > 0) {
                    WaterBill bill = billingService.generateBill(householdName, "Monthly Cycle", litres);
                    billingView.displayBill(bill);
                } else {
                    billingView.showMessage("No recorded usage found. Please log fixture usage first or enter a volume greater than 0 L.");
                }
            } else if (choice == 3) {
                billingView.displayBillHistory(billingService.getBillHistory());
                String billId = billingView.promptBillIdToPay();
                if (!billId.isEmpty()) {
                    boolean updated = billingService.markBillAsPaid(billId);
                    billingView.showMessage(updated ? "Bill marked as PAID." : "Bill ID not found.");
                }
            } else if (choice == 0) {
                running = false;
            } else {
                billingView.showMessage("Invalid option. Please enter 0 to 3.");
            }
        }
    }
}