package analytics_module.entity;

public class FixtureUsageSummary {
    private String fixtureName;
    private String fixtureCategory;
    private int usageCount;
    private double totalLitres;
    private double percentageOfTotal;
    private boolean highConsumption;

    public FixtureUsageSummary(String fixtureName, String fixtureCategory, int usageCount,
                               double totalLitres, double percentageOfTotal, boolean highConsumption) {
        setFixtureName(fixtureName);
        setFixtureCategory(fixtureCategory);
        setUsageCount(usageCount);
        setTotalLitres(totalLitres);
        setPercentageOfTotal(percentageOfTotal);
        setHighConsumption(highConsumption);
    }

    public String getFixtureName() { return fixtureName; }
    public void setFixtureName(String fixtureName) {
        this.fixtureName = (fixtureName == null || fixtureName.isEmpty()) ? "Unknown" : fixtureName;
    }

    public String getFixtureCategory() { return fixtureCategory; }
    public void setFixtureCategory(String fixtureCategory) {
        this.fixtureCategory = (fixtureCategory == null || fixtureCategory.isEmpty()) ? "General" : fixtureCategory;
    }

    public int getUsageCount() { return usageCount; }
    public void setUsageCount(int usageCount) {
        this.usageCount = (usageCount < 0) ? 0 : usageCount;
    }

    public double getTotalLitres() { return totalLitres; }
    public void setTotalLitres(double totalLitres) {
        this.totalLitres = (totalLitres < 0) ? 0.0 : totalLitres;
    }

    public double getPercentageOfTotal() { return percentageOfTotal; }
    public void setPercentageOfTotal(double percentageOfTotal) {
        this.percentageOfTotal = (percentageOfTotal < 0) ? 0.0 : percentageOfTotal;
    }

    public boolean isHighConsumption() { return highConsumption; }
    public void setHighConsumption(boolean highConsumption) { this.highConsumption = highConsumption; }

    @Override
    public String toString() {
        return String.format("%s (%s): %.1f L (%.1f%%)",
                fixtureName, fixtureCategory, totalLitres, percentageOfTotal);
    }
}