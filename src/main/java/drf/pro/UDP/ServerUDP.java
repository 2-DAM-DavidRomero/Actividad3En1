package drf.pro.UDP;

import drf.pro.TCP.AdivinarNumeroHilo;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class ServerUDP {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(12345);
            System.out.println("Servidor UDP esperando paquetes...");

            while (true) {
                byte[] receiveData = new byte[1024];
                DatagramPacket receivePacket =
                        new DatagramPacket(receiveData, receiveData.length);

                socket.receive(receivePacket);

                // crear hilo por cliente
                Thread t = new Thread(
                        new SacarNumerosPrimos(socket, receivePacket)
                );
                t.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
