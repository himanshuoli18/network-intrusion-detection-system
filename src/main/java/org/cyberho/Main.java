package org.cyberho;

import org.cyberho.capture.PacketCapture;
import org.cyberho.config.IDSConfig;
import org.cyberho.detector.IntrusionDetector;
import org.cyberho.manager.AlertManager;
import org.cyberho.monitor.NetworkMonitor;
import org.cyberho.service.StatisticsService;

public class Main {

    public static void main(String[] args) {

        IDSConfig config = new IDSConfig(5, 5, 60);

        IntrusionDetector intrusionDetector =
                new IntrusionDetector(config);

        AlertManager alertManager = new AlertManager();

        StatisticsService statisticsService =
                new StatisticsService();

        NetworkMonitor networkMonitor = new NetworkMonitor(
                intrusionDetector,
                alertManager,
                statisticsService
        );

        try {

            PacketCapture packetCapture =
                    new PacketCapture(networkMonitor);

            packetCapture.startCapture();

        } catch (Exception e) {

            System.out.println("Packet capture failed: "
                    + e.getMessage());
        }
    }
}