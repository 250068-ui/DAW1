package ejemplo3;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

//        System.out.println("Primer fichero: "+ args[0]);
//        System.out.println("Segundo fichero: "+ args[1]);


        if (sonIgualesLosFicheros(args[0],args[1])) {

            System.out.println("Los ficheros son iguales");
        }else{

            System.out.println("No son iguales");

        }
    }

    public static boolean sonIgualesLosFicheros(String fichero1, String fichero2){

        boolean sonIguales = true;


        try (FileInputStream fis1 = new FileInputStream(fichero1); FileInputStream fis2 = new FileInputStream(fichero2)){

            int leido1;
            int leido2;


                do {

                leido1 = fis1.read();
                leido2 = fis2.read();

                if(leido1 != leido2){

                    sonIguales = false;

                }else {
                    sonIguales = true;
                }

            }while(sonIguales && leido1 != -1);



        }catch (FileNotFoundException e){


            System.out.println("No se ha podido abrir fichero");
        }catch (IOException e){


            System.out.println("No se ha podido leer un fichero");
        }



        return sonIguales;
    }

}
