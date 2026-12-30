package org.cyberho.detector;

import org.cyberho.config.IDSConfig;
import java.util.*;
import org.cyberho.model.AlertSeverity;
import org.cyberho.model.NetworkEvent;
import org.cyberho.model.SecurityAlert;

public class PortScanDetector {

    private final IDSConfig config;

    private final Map<String, Map<Integer, Long>> ipPortTracker = new HashMap<>();
    private final Set<String> alertedIPs = new HashSet<>();

    public PortScanDetector(IDSConfig config) {
        this.config = config;
    }

    public SecurityAlert analyze(NetworkEvent event) {

        long currentTime = System.currentTimeMillis();

        String sourceIP = event.getSourceIP();
        int destinationPort = event.getDestinationPort();

        Map<Integer, Long> portMap =
                ipPortTracker.computeIfAbsent(sourceIP, key -> new HashMap<>());

        portMap.put(destinationPort, currentTime);

        long windowMillis = config.getDetectionWindowSeconds() * 1000L;

        portMap.entrySet().removeIf(
                entry -> currentTime - entry.getValue() > windowMillis
        );
        System.out.println(
                "PORT SCAN CHECK | IP: " + sourceIP
                        + " | Unique Ports: " + portMap.size()
                        + " | Ports: " + portMap.keySet()
        );

        if (portMap.size() >= config.getPortScanThreshold()
                && !alertedIPs.contains(sourceIP)) {

            alertedIPs.add(sourceIP);

            return new SecurityAlert(
                    sourceIP,
                    "PORT_SCAN",
                    "Possible port scan detected. Unique ports accessed: " + portMap.size(),
                    AlertSeverity.HIGH
            );
        }

        return null;
    }
}