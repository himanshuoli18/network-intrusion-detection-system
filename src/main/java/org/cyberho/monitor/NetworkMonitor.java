package org.cyberho.monitor;

import org.cyberho.detector.IntrusionDetector;
import org.cyberho.manager.AlertManager;
import org.cyberho.model.LoginEvent;
import org.cyberho.model.NetworkEvent;
import org.cyberho.model.SecurityAlert;
import org.cyberho.service.StatisticsService;

public class NetworkMonitor {

    private final IntrusionDetector intrusionDetector;
    private final AlertManager alertManager;
    private final StatisticsService statisticsService;

    public NetworkMonitor(
            IntrusionDetector intrusionDetector,
            AlertManager alertManager,
            StatisticsService statisticsService) {

        this.intrusionDetector = intrusionDetector;
        this.alertManager = alertManager;
        this.statisticsService = statisticsService;
    }

    public void processEvent(NetworkEvent event) {

        statisticsService.recordNetworkEvent();

        SecurityAlert alert = intrusionDetector.analyze(event);

        if (alert != null) {
            alertManager.addAlert(alert);
            statisticsService.recordAlert(alert);
        }
    }

    public void processEvent(LoginEvent event) {

        statisticsService.recordLoginEvent();

        SecurityAlert alert = intrusionDetector.analyze(event);

        if (alert != null) {
            alertManager.addAlert(alert);
            statisticsService.recordAlert(alert);
        }
    }
}