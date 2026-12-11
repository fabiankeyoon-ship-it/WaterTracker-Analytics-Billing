package analytics_module.controller;

import Household_Fixture_Usage.service.UsageService;
import Household_Module.entity.WaterFixture;
import analytics_module.entity.FixtureUsageSummary;
import analytics_module.entity.UsageSummaryReport;
import analytics_module.service.AnalyticsService;
import analytics_module.view.AnalyticsView;
import java.util.ArrayList;
import java.util.List;

public class AnalyticsController {
    private static AnalyticsController instance;

    private AnalyticsService analyticsService;
    private AnalyticsView analyticsView;
    private UsageService usageService;

    private AnalyticsController(AnalyticsService analyticsService,
                                AnalyticsView analyticsView,
                                UsageService usageService) {
        this.analyticsService = analyticsService;
        this.analyticsView = analyticsView;
        this.usageService = usageService;
    }

    public static AnalyticsController getInstance(AnalyticsService analyticsService,
                                                  AnalyticsView analyticsView,
                                                  UsageService usageService) {
        if (instance == null) {
            instance = new AnalyticsController(analyticsService, analyticsView, usageService);
        }
        return instance;
    }

    public void run(String householdName) {
        boolean running = true;
        while (running) {
            int choice = analyticsView.showMenu();

            if (choice == 1 || choice == 2 || choice == 3) {
                List<FixtureUsageSummary> realData = loadFixtureData();
                if (realData.isEmpty()) {
                    analyticsView.showMessage("No usage records found. Please log household fixture usage first.");
                    continue;
                }

                if (choice == 1) {
                    UsageSummaryReport weekly = analyticsService.generateReport(
                            householdName, realData, new AnalyticsService.WeeklyStrategy());
                    analyticsService.getHighConsumptionFixtures(weekly);
                    analyticsView.displayReport(weekly);
                } else if (choice == 2) {
                    UsageSummaryReport monthly = analyticsService.generateReport(
                            householdName, realData, new AnalyticsService.MonthlyStrategy());
                    analyticsService.getHighConsumptionFixtures(monthly);
                    analyticsView.displayReport(monthly);
                } else {
                    UsageSummaryReport current = analyticsService.generateReport(
                            householdName, realData, new AnalyticsService.MonthlyStrategy());
                    List<FixtureUsageSummary> highList = analyticsService.getHighConsumptionFixtures(current);
                    String topFixture = highList.isEmpty() ? null : highList.get(0).getFixtureName();
                    analyticsView.displayHighUsage(highList, analyticsService.generateSavingTip(topFixture));
                }
            } else if (choice == 4) {
                analyticsView.displayHistory(analyticsService.getReportHistory());
            } else if (choice == 0) {
                running = false;
            } else {
                analyticsView.showMessage("Invalid option. Please enter 0 to 4.");
            }
        }
    }

    private List<FixtureUsageSummary> loadFixtureData() {
        List<FixtureUsageSummary> list = new ArrayList<>();
        int count = usageService.getFixtureCount();

        for (int i = 0; i < count; i++) {
            WaterFixture fixture = usageService.getFixture(i);
            double totalLitres = usageService.getUsageOf(fixture);

            if (totalLitres > 0) {
                String category = fixture.getClass().getSimpleName();
                double perUse = fixture.calculateWaterUsage();
                int usageCount = 1;
                if (perUse > 0) {
                    usageCount = (int) Math.round(totalLitres / perUse);
                }

                list.add(new FixtureUsageSummary(
                        fixture.getFixtureName(), category, usageCount, totalLitres, 0.0, false
                ));
            }
        }
        return list;
    }
}
