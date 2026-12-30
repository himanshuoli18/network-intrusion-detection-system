package org.cyberho.model;

import java.time.LocalDateTime;

public class SecurityAlert {

    private final String sourceIP;
    private final String attackType;
    private final String description;
    private final AlertSeverity severity;
    private final LocalDateTime timestamp;

    public SecurityAlert(String sourceIP, String attackType,
                         String description, AlertSeverity severity) {

        this.sourceIP = sourceIP;
        this.attackType = attackType;
        this.description = description;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getAttackType() {
        return attackType;
    }

    public String getDescription() {
        return description;
    }

    public AlertSeverity getSeverity() {
        return severity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}