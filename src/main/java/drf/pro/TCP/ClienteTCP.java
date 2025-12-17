package drf.pro.TCP;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCP {

    public static void main(String[] args) {
        boolean seguir = true;
        Scanner teclado = new Scanner(System.in);
        int numero;
        String resultado;
        String volverAJugar;

        try {
            Socket socket = new Socket("localhost", 12345);
            System.out.println("Conexion establecida con el servidor.");


            while (seguir) {
                System.out.print("Introduce un numero entre (1-100): ");
                numero = teclado.nextInt();
                teclado.nextLine(); // limpiar buffer

                // Si el usuario introduce 0, salimos
                if (numero > 100 || numero < 1) {
                    System.out.println("Por favor introduce un numero dentro del rango");
                }else if (numero == -1) {
                        seguir = false;
                } else {

                    resultado = mandarProblema(numero, socket);

                    if (resultado.equalsIgnoreCase("Número correcto")){
                        System.out.println("Deseas jugar de nuevo (S/N)");
                        volverAJugar = teclado.nextLine();
                        if (volverAJugar.equalsIgnoreCase("N")){
                            break;
                        }
                        else {
                            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                            mandarProblema(-1,socket);
                        }
                    }


                }
                System.out.println("Introduce (-1) si desea salir");

            }
            // Cerrar el socket cuando termines de usarlo
            socket.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public static String mandarProblema(int numero, Socket socket) {
        String resultadp = "";
        try {
            // Obtenemos el flujo de salida del socket para enviar datos al servidor
            OutputStream outputStream = socket.getOutputStream();

            // Creamos un PrintWriter para enviar texto de forma sencilla
            // El segundo parámetro "true" indica que se hace auto-flush (se envía inmediatamente)
            PrintWriter enviar = new PrintWriter(outputStream, true);

            // Enviamos la operación formateada al servidor
            enviar.println(numero);

            // Obtenemos el flujo de entrada del socket para recibir datos del servidor
            InputStream inputStream = socket.getInputStream();

            // Creamos un BufferedReader para leer líneas de texto del servidor
            BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));

            // Leemos la primera línea que nos envía el servidor (el resultado de la operación)
            resultadp = in.readLine();

            // Mostramos el resultado en consola
            System.out.println(resultadp);

        } catch (IOException e) {
            // Si ocurre un error de entrada/salida con el socket, se imprime la traza
            e.printStackTrace();
        }
        return resultadp;
    }
}
