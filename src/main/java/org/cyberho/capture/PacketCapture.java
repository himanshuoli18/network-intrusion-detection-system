
package org.cyberho.capture;

import org.cyberho.monitor.NetworkMonitor;
import org.cyberho.processor.PacketProcessor;

import org.pcap4j.core.PcapHandle;
import org.pcap4j.core.PcapNetworkInterface;
import org.pcap4j.core.Pcaps;
import org.pcap4j.core.PcapNetworkInterface.PromiscuousMode;
import org.pcap4j.core.PacketListener;

public class PacketCapture {

    private final PacketProcessor packetProcessor;

    public PacketCapture(NetworkMonitor networkMonitor) {
        this.packetProcessor = new PacketProcessor(networkMonitor);
    }

    public void startCapture() throws Exception {

        System.out.println("Available network interfaces:");

        PcapNetworkInterface networkInterface =
                Pcaps.getDevByName("lo0");

        if (networkInterface == null) {
            System.out.println("Loopback interface lo0 not found.");
            return;
        }

        System.out.println("Selected interface: "
                + networkInterface.getName());

        PcapHandle handle = networkInterface.openLive(
                65536,
                PromiscuousMode.PROMISCUOUS,
                10
        );

        System.out.println("\nLive packet monitoring started...");
        System.out.println("Monitoring loopback traffic.");
        System.out.println("Press Ctrl + C to stop.\n");

        PacketListener listener = packetProcessor::process;

        try {
            handle.loop(-1, listener);
        } finally {
            handle.close();
            System.out.println("Packet monitoring stopped.");
        }
    }
}
