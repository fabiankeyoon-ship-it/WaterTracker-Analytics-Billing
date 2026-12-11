package billing_module.entity;

public class WaterTariff {
    private String tariffCode;
    private String providerName;
    private double tier1Rate;
    private double tier2Rate;
    private double tier3Rate;
    private double minimumCharge;

    public WaterTariff(String tariffCode, String providerName,
                       double tier1Rate, double tier2Rate,
                       double tier3Rate, double minimumCharge) {
        setTariffCode(tariffCode);
        setProviderName(providerName);
        setTier1Rate(tier1Rate);
        setTier2Rate(tier2Rate);
        setTier3Rate(tier3Rate);
        setMinimumCharge(minimumCharge);
    }

    public String getTariffCode() { return tariffCode; }
    public void setTariffCode(String tariffCode) { this.tariffCode = tariffCode; }

    public String getProviderName() { return providerName; }
    public void setProviderName(String providerName) { this.providerName = providerName; }

    public double getTier1Rate() { return tier1Rate; }
    public void setTier1Rate(double tier1Rate) {
        this.tier1Rate = (tier1Rate < 0) ? 0.0 : tier1Rate;
    }

    public double getTier2Rate() { return tier2Rate; }
    public void setTier2Rate(double tier2Rate) {
        this.tier2Rate = (tier2Rate < 0) ? 0.0 : tier2Rate;
    }

    public double getTier3Rate() { return tier3Rate; }
    public void setTier3Rate(double tier3Rate) {
        this.tier3Rate = (tier3Rate < 0) ? 0.0 : tier3Rate;
    }

    public double getMinimumCharge() { return minimumCharge; }
    public void setMinimumCharge(double minimumCharge) {
        this.minimumCharge = (minimumCharge < 0) ? 0.0 : minimumCharge;
    }

    @Override
    public String toString() {
        return String.format("%s (%s): RM%.2f / RM%.2f / RM%.2f (Min RM%.2f)",
                tariffCode, providerName, tier1Rate, tier2Rate, tier3Rate, minimumCharge);
    }
}