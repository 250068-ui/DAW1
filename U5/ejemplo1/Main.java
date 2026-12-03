package ejemplo1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    static void main() {

        FileReader fr = null;

        try {


             fr = new FileReader("/home/estudiante/Escritorio/tontada.txt");

             int leido = fr.read();

             while(leido !=-1){

                 System.out.println((char)leido);
                 leido = fr.read();


             }


        } catch (FileNotFoundException e) {
            System.out.println("No se ha podido encontrar el fichero");
        } catch (IOException e) {

            System.out.println("No se ha podido leer el caracter");
        }


        try {

            int leido;

            do {
                leido = fr.read();
            }while(leido !=1);

            System.out.println((char)fr.read());
        }catch (IOException I){

            System.out.println("No se ha podido leer el caracter");
        }


    }
}
