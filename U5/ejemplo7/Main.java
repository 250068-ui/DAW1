package ejemplo7;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("/home/estudiante/lineas.txt"))){

            for (int i = 0; i < 10; i++) {

                bw.write("Esta es la linea de numero" + (i+1));
                bw.newLine();

            }

            bw.flush();

        } catch (IOException e) {

            System.out.println("No se ha podido escribir en el fichero");

        }
    }
}
