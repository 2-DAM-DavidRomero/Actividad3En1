package drf.pro.TCP;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerTCP {
    public static void main(String[] args) {
        try {
            // Crear un ServerSocket que escucha en el puerto 12345
            // Esto permite que el servidor acepte conexiones TCP de los clientes en ese puerto
            ServerSocket serverSocket = new ServerSocket(12345);
            System.out.println("Servidor esperando conexiones...");

            // Bucle infinito para aceptar y manejar múltiples clientes
            while (true) {

                // Espera a que un cliente se conecte (llamada bloqueante)
                Socket clientSocket = serverSocket.accept();
                System.out.println("Nuevo cliente conectado.");

                // Crear un hilo para atender al cliente de forma independiente
                // Cada cliente se maneja en un hilo separado usando la clase CalculadoraHilo
                Thread clientThread = new Thread(new AdivinarNumeroHilo(clientSocket));

                // Iniciar el hilo para que ejecute su método run()
                clientThread.start();
            }

        } catch (IOException e) {
            // Captura errores relacionados con la entrada/salida, como problemas al abrir el puerto
            e.printStackTrace();
        }
    }
}
