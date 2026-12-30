package org.cyberho.model;

import java.time.LocalDateTime;

public class LoginEvent {

    private final String sourceIP;
    private final String username;
    private final boolean successful;
    private final LocalDateTime timestamp;

    public LoginEvent(String sourceIP, String username, boolean successful) {
        this.sourceIP = sourceIP;
        this.username = username;
        this.successful = successful;
        this.timestamp = LocalDateTime.now();
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getUsername() {
        return username;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}