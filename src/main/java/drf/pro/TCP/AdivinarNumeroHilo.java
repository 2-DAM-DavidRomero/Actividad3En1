package drf.pro.TCP;

import java.io.*;
import java.net.Socket;

public class AdivinarNumeroHilo implements Runnable {
    private int random =(int) (Math.random()*100)+1;
    private Socket clientSocket;

    // Constructor: recibe el socket del cliente y lo guarda
    public AdivinarNumeroHilo(Socket socket) {
        this.clientSocket = socket;
    }

    // Método que se ejecuta cuando el hilo se inicia
    @Override
    public void run() {
        String result; // Variable donde se guardará el resultado de la operación

        try {
            // -------------------------------------------------------------
            // Flujo de entrada: leemos los datos que envía el cliente
            // -------------------------------------------------------------
            InputStream mensajeDeCliente = clientSocket.getInputStream();
            // getInputStream() devuelve un flujo de bytes desde el cliente.
            // Todo lo que el cliente envía por su OutputStream llega aquí.

            BufferedReader lectorMensaje = new BufferedReader(
                    new InputStreamReader(mensajeDeCliente)
            );
            // InputStreamReader convierte bytes en caracteres (UTF-8 por defecto),
            // y BufferedReader permite leer líneas completas con readLine().
            // Esto es útil para protocolos simples basados en texto, como nuestra calculadora.

            // -------------------------------------------------------------
            // Flujo de salida: enviamos datos al cliente
            // -------------------------------------------------------------
            OutputStream outputStream = clientSocket.getOutputStream();
            // getOutputStream() nos da un canal para enviar bytes al cliente.

            PrintWriter enviar = new PrintWriter(outputStream, true);
            // PrintWriter permite escribir texto fácilmente.
            // El parámetro 'true' activa el auto-flush: cada println() se envía inmediatamente
            // al cliente sin necesidad de llamar manualmente a flush().

            String operacion; // Variable donde guardaremos la operación que nos envíe el cliente

            // -------------------------------------------------------------
            // Bucle principal de comunicación con el cliente
            // -------------------------------------------------------------
            while ((operacion = lectorMensaje.readLine()) != null) {
                // readLine() bloquea hasta que el cliente envía una línea de texto.
                // Devuelve null si el cliente se desconecta.

                // Calculamos el resultado de la operación recibida
                // Este método parsea la cadena y realiza la operación matemática
                result = adivinar(operacion);

                // Enviamos el resultado al cliente
                // Esto demuestra la comunicación bidireccional típica en sockets:
                // cliente envía -> servidor procesa -> servidor responde
                enviar.println(result);
            }

            // -------------------------------------------------------------
            // Cuando readLine() devuelve null, el cliente se ha desconectado
            // -------------------------------------------------------------
            System.out.println("Cliente desconectado.");

            // Cerramos el socket del cliente para liberar recursos
            // Importante: siempre hay que cerrar sockets y streams para evitar fugas de memoria
            clientSocket.close();

        } catch (IOException e) {
            // Captura errores de entrada/salida:
            // - Cliente se desconecta abruptamente
            // - Problemas de red
            // - Fallos al abrir o cerrar flujos
            e.printStackTrace();
        }
    }

    public String adivinar(String operacion){
        String resultado = "";
        int num = Integer.parseInt(operacion);

        if (num == -1) {
            random = (int) (Math.random()*100)+1;
            resultado = "Número reiniciado";
        } else if (num<random) {
            resultado = "El número es mayor";
        }else if (num>random){
            resultado = "El número es menor";
        } else if (num== random){
            resultado = "Número correcto";
        }

        return resultado;
    }
}
