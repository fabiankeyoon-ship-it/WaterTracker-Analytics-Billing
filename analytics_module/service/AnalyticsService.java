package analytics_module.service;

import analytics_module.entity.FixtureUsageSummary;
import analytics_module.entity.UsageSummaryReport;
import analytics_module.entity.UsageSummaryReport.ReportPeriod;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AnalyticsService {
    // Nested Interface & @Override Implementations (keeps everything in 1 service file)
    public interface ReportStrategy {
        ReportPeriod getReportPeriod();
    }

    public static class WeeklyStrategy implements ReportStrategy {
        @Override
        public ReportPeriod getReportPeriod() {
            return ReportPeriod.WEEKLY;
        }
    }

    public static class MonthlyStrategy implements ReportStrategy {
        @Override
        public ReportPeriod getReportPeriod() {
            return ReportPeriod.MONTHLY;
        }
    }

    private double thresholdPercent;
    private List<UsageSummaryReport> reportHistory;

    public AnalyticsService(double thresholdPercent) {
        this.thresholdPercent = thresholdPercent;
        this.reportHistory = new ArrayList<>();
    }

    public UsageSummaryReport generateReport(String householdName,
                                             List<FixtureUsageSummary> breakdowns,
                                             ReportStrategy strategy) {
        ReportPeriod period = strategy.getReportPeriod();
        int days = period.getDays();
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days - 1);

        double totalLitres = 0.0;
        for (int i = 0; i < breakdowns.size(); i++) {
            totalLitres = totalLitres + breakdowns.get(i).getTotalLitres();
        }

        for (int i = 0; i < breakdowns.size(); i++) {
            FixtureUsageSummary item = breakdowns.get(i);
            if (totalLitres > 0) {
                item.setPercentageOfTotal((item.getTotalLitres() / totalLitres) * 100.0);
            } else {
                item.setPercentageOfTotal(0.0);
            }
        }

        double dailyAverage = totalLitres / days;
        String reportId = "RPT-" + (reportHistory.size() + 1);

        UsageSummaryReport report = new UsageSummaryReport(
                reportId, householdName, period,
                startDate, endDate, totalLitres, dailyAverage
        );
        report.setFixtureBreakdowns(breakdowns);
        reportHistory.add(report);
        return report;
    }

    public List<FixtureUsageSummary> getHighConsumptionFixtures(UsageSummaryReport report) {
        List<FixtureUsageSummary> highList = new ArrayList<>();
        List<FixtureUsageSummary> allItems = report.getFixtureBreakdowns();

        for (int i = 0; i < allItems.size(); i++) {
            FixtureUsageSummary item = allItems.get(i);
            if (item.getPercentageOfTotal() >= thresholdPercent) {
                item.setHighConsumption(true);
                highList.add(item);
            }
        }
        return highList;
    }

    public String generateSavingTip(String fixtureName) {
        if (fixtureName == null) {
            return "Log daily water usage to receive SDG 6 water-saving tips.";
        }
        String name = fixtureName.toLowerCase();
        if (name.contains("shower")) {
            return "Shortening shower time by 2 minutes saves around 19 litres per shower.";
        } else if (name.contains("toilet")) {
            return "Use the half-flush button and check toilet tanks for leaks.";
        } else if (name.contains("wash")) {
            return "Wait for a full laundry load before running the washing machine.";
        } else {
            return "Turn off taps tightly and install low-flow aerators.";
        }
    }

    public List<UsageSummaryReport> getReportHistory() {
        return reportHistory;
    }
}
