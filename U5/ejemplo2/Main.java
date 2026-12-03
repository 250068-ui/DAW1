package ejemplo2;

import jdk.swing.interop.SwingInterOpUtils;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static void main() {

        escribePremiados();
       muestraPremiados();

    }

    public static void escribePremiados(){

        for (int i = 0; i <100; ++i){

            try (FileWriter fw = new FileWriter("premiados.txt",true)){

                fw.write(dameNumeroPremiado());
                fw.write("\n");

            }catch (IOException e){

                System.out.println("El fichero no se ha encontrado");

            }



        }
    }

    public static void muestraPremiados(){

        try (FileReader fr = new FileReader("premiados.txt")){

            int leido = fr.read();

            while(leido != -1) {
                System.out.print((char)leido);
                leido = fr.read();
            }


        } catch (IOException e) {

            System.out.println("ERROR");

        }


    }

    public static String dameNumeroPremiado(){

        String premiado = String.format("%5d",(int)(Math.random()*10000));

        return premiado;
    }

    }



