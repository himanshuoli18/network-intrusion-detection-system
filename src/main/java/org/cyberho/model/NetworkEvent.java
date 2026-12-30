package org.cyberho.model;

import java.time.LocalDateTime;

public class NetworkEvent {

    private final String sourceIP;
    private final String destinationIP;
    private final int destinationPort;
    private final LocalDateTime timestamp;

    public NetworkEvent(String sourceIP, String destinationIP, int destinationPort) {
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.destinationPort = destinationPort;
        this.timestamp = LocalDateTime.now();
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getDestinationIP() {
        return destinationIP;
    }

    public int getDestinationPort() {
        return destinationPort;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}