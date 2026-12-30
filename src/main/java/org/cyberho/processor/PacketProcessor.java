package org.cyberho.processor;

import org.cyberho.monitor.NetworkMonitor;
import org.cyberho.model.NetworkEvent;

import org.pcap4j.packet.Packet;
import org.pcap4j.packet.IpV4Packet;
import org.pcap4j.packet.TcpPacket;
import org.pcap4j.packet.UdpPacket;

public class PacketProcessor {

    private final NetworkMonitor networkMonitor;

    public PacketProcessor(NetworkMonitor networkMonitor) {
        this.networkMonitor = networkMonitor;
    }

    public void process(Packet packet) {

        if (!packet.contains(IpV4Packet.class)) {
            return;
        }

        IpV4Packet ipPacket = packet.get(IpV4Packet.class);

        String sourceIP =
                ipPacket.getHeader().getSrcAddr().getHostAddress();

        String destinationIP =
                ipPacket.getHeader().getDstAddr().getHostAddress();

        int destinationPort;
        String protocol;

        if (packet.contains(TcpPacket.class)) {

            TcpPacket tcpPacket = packet.get(TcpPacket.class);

            destinationPort =
                    tcpPacket.getHeader().getDstPort().valueAsInt();

            protocol = "TCP";

        } else if (packet.contains(UdpPacket.class)) {

            UdpPacket udpPacket = packet.get(UdpPacket.class);

            destinationPort =
                    udpPacket.getHeader().getDstPort().valueAsInt();

            protocol = "UDP";

        } else {
            return;
        }

        System.out.println("\n--- REAL PACKET CAPTURED ---");
        System.out.println("Source IP      : " + sourceIP);
        System.out.println("Destination IP : " + destinationIP);
        System.out.println("Protocol       : " + protocol);
        System.out.println("Destination Port: " + destinationPort);

        NetworkEvent event = new NetworkEvent(
                sourceIP,
                destinationIP,
                destinationPort
        );

        networkMonitor.processEvent(event);
    }
}