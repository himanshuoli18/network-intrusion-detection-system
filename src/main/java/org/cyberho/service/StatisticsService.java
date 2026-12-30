package org.cyberho.service;

import org.cyberho.model.SecurityAlert;

public class StatisticsService {

    private int totalNetworkEvents;
    private int totalLoginEvents;
    private int totalAlerts;
    private int portScanAlerts;
    private int bruteForceAlerts;

    public void recordNetworkEvent() {
        totalNetworkEvents++;
    }

    public void recordLoginEvent() {
        totalLoginEvents++;
    }

    public void recordAlert(SecurityAlert alert) {

        if (alert == null) {
            return;
        }

        totalAlerts++;

        switch (alert.getAttackType()) {

            case "PORT_SCAN" -> portScanAlerts++;

            case "BRUTE_FORCE" -> bruteForceAlerts++;
        }
    }

    public void displayStatistics() {

        System.out.println("\n========== IDS STATISTICS ==========");
        System.out.println("Network Events  : " + totalNetworkEvents);
        System.out.println("Login Events    : " + totalLoginEvents);
        System.out.println("Total Alerts    : " + totalAlerts);
        System.out.println("Port Scan Alerts: " + portScanAlerts);
        System.out.println("Brute Force     : " + bruteForceAlerts);
        System.out.println("====================================");
    }
}