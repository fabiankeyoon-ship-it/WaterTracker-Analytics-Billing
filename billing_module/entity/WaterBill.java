package billing_module.entity;

import java.time.LocalDate;

public class WaterBill {
    public enum PaymentStatus {
        UNPAID,
        PAID
    }

    private String billId;
    private String householdName;
    private String billingPeriod;
    private LocalDate issueDate;
    private double totalCubicMeters;
    private double totalAmountPayable;
    private PaymentStatus status;
    private WaterTariff appliedTariff;

    public WaterBill(String billId, String householdName, String billingPeriod,
                     LocalDate issueDate, double totalCubicMeters,
                     double totalAmountPayable, PaymentStatus status, WaterTariff appliedTariff) {
        setBillId(billId);
        setHouseholdName(householdName);
        setBillingPeriod(billingPeriod);
        setIssueDate(issueDate);
        setTotalCubicMeters(totalCubicMeters);
        setTotalAmountPayable(totalAmountPayable);
        setStatus(status);
        setAppliedTariff(appliedTariff);
    }

    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }

    public String getHouseholdName() { return householdName; }
    public void setHouseholdName(String householdName) { this.householdName = householdName; }

    public String getBillingPeriod() { return billingPeriod; }
    public void setBillingPeriod(String billingPeriod) { this.billingPeriod = billingPeriod; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public double getTotalCubicMeters() { return totalCubicMeters; }
    public void setTotalCubicMeters(double totalCubicMeters) {
        this.totalCubicMeters = (totalCubicMeters < 0) ? 0.0 : totalCubicMeters;
    }

    public double getTotalAmountPayable() { return totalAmountPayable; }
    public void setTotalAmountPayable(double totalAmountPayable) {
        this.totalAmountPayable = (totalAmountPayable < 0) ? 0.0 : totalAmountPayable;
    }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public WaterTariff getAppliedTariff() { return appliedTariff; }
    public void setAppliedTariff(WaterTariff appliedTariff) { this.appliedTariff = appliedTariff; }

    @Override
    public String toString() {
        return String.format("[%s] %.2f m3 | RM %.2f | %s",
                billId, totalCubicMeters, totalAmountPayable, status);
    }
}