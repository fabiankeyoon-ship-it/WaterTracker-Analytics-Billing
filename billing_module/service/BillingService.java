package billing_module.service;

import billing_module.entity.WaterBill;
import billing_module.entity.WaterBill.PaymentStatus;
import billing_module.entity.WaterTariff;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillingService {
    // 1 calculation mode and 1 service file
    public interface TariffCalculator {
        double calculateCost(double totalLitres, WaterTariff tariff);
    }

    public static class AirSelangorCalculator implements TariffCalculator {
        @Override
        public double calculateCost(double totalLitres, WaterTariff tariff) {
            double cubicMeters = totalLitres / 1000.0;
            double cost;

            if (cubicMeters <= 20.0) {
                cost = cubicMeters * tariff.getTier1Rate();
            } else if (cubicMeters <= 35.0) {
                cost = (20.0 * tariff.getTier1Rate())
                        + ((cubicMeters - 20.0) * tariff.getTier2Rate());
            } else {
                cost = (20.0 * tariff.getTier1Rate())
                        + (15.0 * tariff.getTier2Rate())
                        + ((cubicMeters - 35.0) * tariff.getTier3Rate());
            }

            if (cost < tariff.getMinimumCharge()) {
                cost = tariff.getMinimumCharge();
            }
            return cost;
        }
    }

    private WaterTariff activeTariff;
    private TariffCalculator calculator;
    private List<WaterBill> billHistory;

    public BillingService(WaterTariff activeTariff, TariffCalculator calculator) {
        this.activeTariff = activeTariff;
        this.calculator = calculator;
        this.billHistory = new ArrayList<>();
    }

    public WaterBill generateBill(String householdName, String period, double totalLitres) {
        double cubicMeters = totalLitres / 1000.0;
        double amount = calculator.calculateCost(totalLitres, activeTariff);
        String billId = "BILL-" + (billHistory.size() + 1);

        WaterBill bill = new WaterBill(
                billId, householdName, period, LocalDate.now(),
                cubicMeters, amount, PaymentStatus.UNPAID, activeTariff
        );
        billHistory.add(bill);
        return bill;
    }

    public boolean markBillAsPaid(String billId) {
        for (int i = 0; i < billHistory.size(); i++) {
            WaterBill bill = billHistory.get(i);
            if (bill.getBillId().equalsIgnoreCase(billId)) {
                bill.setStatus(PaymentStatus.PAID);
                return true;
            }
        }
        return false;
    }

    public WaterTariff getActiveTariff() {
        return activeTariff;
    }

    public List<WaterBill> getBillHistory() {
        return billHistory;
    }
}