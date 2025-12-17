package drf.pro.UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class ClienteUDP {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num;
        boolean seguir = true;
        try {
            // Establecer conexion con el servidor en el puerto 12345
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost"); // Direccion IP del servidor
            int serverPort = 12345; // Puerto del servidor            System.out.println("Conexion establecida con el servidor.");

            while (seguir) {
                System.out.print("Introduce un numero entero positivo: ");
                num = teclado.nextInt();
                teclado.nextLine(); // limpiar buffer

                // Si el usuario introduce -1, salimos
                if (num == -1) {
                    System.out.println("Saliendo del programa...");
                    break;
                } else if (num <=1) {
                    System.out.println("Introduce un valor valido (Mayor que 0)");
                }else {
                    mandarProblema(String.valueOf(num), socket,serverAddress,serverPort);

                }
            }

            // Cerrar el socket cuando termines de usarlo
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void mandarProblema(String operacionFormateada, DatagramSocket socket,InetAddress serverAddress,int serverPort){
        try {
            byte[] sendData = operacionFormateada.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, serverPort);
            socket.send(sendPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);

            String resultado = new String(receivePacket.getData(), 0, receivePacket.getLength(), StandardCharsets.UTF_8);
            System.out.println("Números primos: " + resultado);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
