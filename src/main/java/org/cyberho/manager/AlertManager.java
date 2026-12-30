package org.cyberho.manager;

import java.util.ArrayList;
import java.util.List;
import org.cyberho.model.SecurityAlert;

public class AlertManager {

    private final List<SecurityAlert> alerts = new ArrayList<>();

    public void addAlert(SecurityAlert alert) {

        if (alert != null) {
            alerts.add(alert);
            displayAlert(alert);
        }
    }

    private void displayAlert(SecurityAlert alert) {

        System.out.println("\n");
        System.out.println("\033[41;97m********************************************\033[0m");
        System.out.println("\033[41;97m           SECURITY ALERT DETECTED!         \033[0m");
        System.out.println("\033[41;97m********************************************\033[0m");

        System.out.println("\033[1;31mAttack Type : " + alert.getAttackType() + "\033[0m");
        System.out.println("\033[1;31mSource IP   : " + alert.getSourceIP() + "\033[0m");
        System.out.println("\033[1;31mSeverity    : " + alert.getSeverity() + "\033[0m");
        System.out.println("\033[1;33mDescription : " + alert.getDescription() + "\033[0m");
        System.out.println("\033[1;36mTimestamp   : " + alert.getTimestamp() + "\033[0m");

        System.out.println("\033[41;97m********************************************\033[0m\n");
    }

    public List<SecurityAlert> getAllAlerts() {
        return new ArrayList<>(alerts);
    }

    public int getAlertCount() {
        return alerts.size();
    }
}