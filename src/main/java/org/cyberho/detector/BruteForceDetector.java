package org.cyberho.detector;

import org.cyberho.config.IDSConfig;
import java.util.*;
import org.cyberho.model.AlertSeverity;
import org.cyberho.model.LoginEvent;
import org.cyberho.model.SecurityAlert;

public class BruteForceDetector {

    private final IDSConfig config;

    private final Map<String, List<Long>> failedAttempts = new HashMap<>();
    private final Set<String> alertedIPs = new HashSet<>();

    public BruteForceDetector(IDSConfig config) {
        this.config = config;
    }

    public SecurityAlert analyze(LoginEvent event) {

        if (event.isSuccessful()) {
            return null;
        }

        String sourceIP = event.getSourceIP();
        long currentTime = System.currentTimeMillis();

        List<Long> attempts = failedAttempts.computeIfAbsent(
                sourceIP, key -> new ArrayList<>()
        );

        attempts.add(currentTime);

        long windowMillis = config.getDetectionWindowSeconds() * 1000L;

        attempts.removeIf(time -> currentTime - time > windowMillis);

        if (attempts.size() >= config.getFailedAttemptThreshold()
                && !alertedIPs.contains(sourceIP)) {

            alertedIPs.add(sourceIP);

            return new SecurityAlert(
                    sourceIP,
                    "BRUTE_FORCE",
                    "Repeated failed login attempts detected: " + attempts.size(),
                    AlertSeverity.CRITICAL
            );
        }

        return null;
    }
}