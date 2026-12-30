package org.cyberho.detector;

import org.cyberho.config.IDSConfig;
import org.cyberho.model.LoginEvent;
import org.cyberho.model.NetworkEvent;
import org.cyberho.model.SecurityAlert;

public class IntrusionDetector {

    private final PortScanDetector portScanDetector;
    private final BruteForceDetector bruteForceDetector;

    public IntrusionDetector(IDSConfig config) {

        this.portScanDetector = new PortScanDetector(config);
        this.bruteForceDetector = new BruteForceDetector(config);
    }

    public SecurityAlert analyze(NetworkEvent event) {
        return portScanDetector.analyze(event);
    }

    public SecurityAlert analyze(LoginEvent event) {
        return bruteForceDetector.analyze(event);
    }
}