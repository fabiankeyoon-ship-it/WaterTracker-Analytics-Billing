package analytics_module.view;

import analytics_module.entity.FixtureUsageSummary;
import analytics_module.entity.UsageSummaryReport;
import analytics_module.utilities.AnalyticsValidator;
import java.util.List;
import java.util.Scanner;

public class AnalyticsView {
    private Scanner scanner;

    public AnalyticsView(Scanner scanner) {
        this.scanner = scanner;
    }

    public int showMenu() {
        System.out.println("\n=== Analytics & Reporting Engine ===");
        System.out.println("1. Generate Weekly Water Report");
        System.out.println("2. Generate Monthly Water Report");
        System.out.println("3. Show High-Consumption Fixtures & SDG 6 Tip");
        System.out.println("4. View Past Generated Reports");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select option: ");
        return AnalyticsValidator.readMenuChoice(scanner);
    }

    public void displayReport(UsageSummaryReport report) {
        System.out.println("\n===== " + report.getPeriod() + " WATER REPORT =====");
        System.out.println("Report ID     : " + report.getReportId());
        System.out.println("Household     : " + report.getHouseholdName());
        System.out.println("Date Range    : " + report.getStartDate() + " to " + report.getEndDate());
        System.out.println("------------------------------------------");

        List<FixtureUsageSummary> list = report.getFixtureBreakdowns();
        for (int i = 0; i < list.size(); i++) {
            FixtureUsageSummary item = list.get(i);
            String warning = item.isHighConsumption() ? " [HIGH USAGE]" : "";
            System.out.println(item.toString() + warning);
        }

        System.out.println("------------------------------------------");
        System.out.printf("Total Used    : %.1f L%n", report.getTotalLitres());
        System.out.printf("Daily Average : %.1f L/day%n", report.getDailyAverageLitres());
        System.out.println("==========================================");
    }

    public void displayHighUsage(List<FixtureUsageSummary> highList, String tip) {
        System.out.println("\n===== High-Consumption Fixtures =====");
        if (highList.isEmpty()) {
            System.out.println("No fixtures exceeded the high-consumption threshold.");
        } else {
            for (int i = 0; i < highList.size(); i++) {
                System.out.println("- " + highList.get(i).toString());
            }
        }
        System.out.println("SDG 6 Tip: " + tip);
    }

    public void displayHistory(List<UsageSummaryReport> history) {
        System.out.println("\n--- Generated Report History ---");
        if (history.isEmpty()) {
            System.out.println("No reports generated yet.");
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
