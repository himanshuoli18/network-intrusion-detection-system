package org.cyberho.config;

public class IDSConfig {

    private final int portScanThreshold;
    private final int failedAttemptThreshold;
    private final int detectionWindowSeconds;

    public IDSConfig(int portScanThreshold, int failedAttemptThreshold,
                     int detectionWindowSeconds) {

        this.portScanThreshold = portScanThreshold;
        this.failedAttemptThreshold = failedAttemptThreshold;
        this.detectionWindowSeconds = detectionWindowSeconds;
    }

    public int getPortScanThreshold() {
        return portScanThreshold;
    }

    public int getFailedAttemptThreshold() {
        return failedAttemptThreshold;
    }

    public int getDetectionWindowSeconds() {
        return detectionWindowSeconds;
    }
}