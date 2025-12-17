package drf.pro.UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class SacarNumerosPrimos implements Runnable {

    private DatagramSocket socket;
    private DatagramPacket packet;

    public SacarNumerosPrimos(DatagramSocket socket, DatagramPacket packet) {
        this.socket = socket;
        this.packet = packet;
    }

    @Override
    public void run() {
        try {
            String dato = new String(
                    packet.getData(),
                    0,
                    packet.getLength(),
                    StandardCharsets.UTF_8
            );

            int x = Integer.parseInt(dato);
            String respuesta = sacarPrimos(x);

            byte[] sendData = respuesta.getBytes(StandardCharsets.UTF_8);

            DatagramPacket sendPacket = new DatagramPacket(
                    sendData,
                    sendData.length,
                    packet.getAddress(),
                    packet.getPort()
            );

            socket.send(sendPacket);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String sacarPrimos(int x) {
        StringBuilder sb = new StringBuilder();

        for (int i = 2; i <= x; i++) {
            boolean primo = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                sb.append(i).append(",");
            }
        }

        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }

        return sb.toString();
    }


}


