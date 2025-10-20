import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String rutaHijo = "C:\\Users\\Alberto\\Documents\\IntelIJ Projects\\Escritor\\src";

        Process proceso = null;

        try{
            proceso = new ProcessBuilder("java", "-cp", rutaHijo, "Escritor").start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        OutputStream os = proceso.getOutputStream();
        PrintWriter pw = new PrintWriter(os, true);

        String cadena;
        Scanner sc = new Scanner(System.in);

        /*hay que hacer la misma estructura que en el otro lado, pero aparte le pasas
        * la cadena con el PrintWriter al programa hijo*/
        do{
            System.out.println("Introduce una cadena o * para salir: ");
            cadena = sc.nextLine();
            pw.println(cadena);
        }while(!cadena.equalsIgnoreCase("*"));


        try {
            proceso.waitFor();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Codigo de salida del hijo = " + proceso.exitValue());

    }
}