package ejemplo4;

//Realiza un programa que vuelque un array de nombre y un array de edades correspondientes en un archivo en formato nombre edad y
//otro que los lea (DataInputStream, DataOutputStream, writeUTF(nombre), writeInt(edad)).

import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        String nombre = "Pepito";
        int edad = 22;


    }

    public static void muestraContenidoFichero(){





    }



    public static void escribeContenidoFichero() {

        String nombre = "Pepito";
        int edad = 22;

        try(DataOutputStream dos = new DataOutputStream(new FileOutputStream("datos.dat"))){

            dos.writeUTF(nombre);
            dos.writeInt(edad);

        }catch (FileNotFoundException e){

            System.out.println("No se ha encontrado el fichero");

        }catch (IOException e){

            System.out.println("No se ha podido escribir en el fichero");
        }

    }
}
