package analytics_module.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UsageSummaryReport {
    // Nested Enum (no extra file needed)
    public enum ReportPeriod {
        WEEKLY(7),
        MONTHLY(30);

        private final int days;

        ReportPeriod(int days) {
            this.days = days;
        }

        public int getDays() {
            return days;
        }
    }

    private String reportId;
    private String householdName;
    private ReportPeriod period;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalLitres;
    private double dailyAverageLitres;
    private List<FixtureUsageSummary> fixtureBreakdowns;

    public UsageSummaryReport(String reportId, String householdName, ReportPeriod period,
                              LocalDate startDate, LocalDate endDate,
                              double totalLitres, double dailyAverageLitres) {
        setReportId(reportId);
        setHouseholdName(householdName);
        setPeriod(period);
        setStartDate(startDate);
        setEndDate(endDate);
        setTotalLitres(totalLitres);
        setDailyAverageLitres(dailyAverageLitres);
        this.fixtureBreakdowns = new ArrayList<>();
    }

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }

    public String getHouseholdName() { return householdName; }
    public void setHouseholdName(String householdName) { this.householdName = householdName; }

    public ReportPeriod getPeriod() { return period; }
    public void setPeriod(ReportPeriod period) { this.period = period; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public double getTotalLitres() { return totalLitres; }
    public void setTotalLitres(double totalLitres) {
        this.totalLitres = (totalLitres < 0) ? 0.0 : totalLitres;
    }

    public double getDailyAverageLitres() { return dailyAverageLitres; }
    public void setDailyAverageLitres(double dailyAverageLitres) {
        this.dailyAverageLitres = (dailyAverageLitres < 0) ? 0.0 : dailyAverageLitres;
    }

    public List<FixtureUsageSummary> getFixtureBreakdowns() { return fixtureBreakdowns; }
    public void setFixtureBreakdowns(List<FixtureUsageSummary> fixtureBreakdowns) {
        this.fixtureBreakdowns = fixtureBreakdowns;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s to %s) - Total: %.1f L | Avg: %.1f L/day",
                reportId, period, startDate, endDate, totalLitres, dailyAverageLitres);
    }
}