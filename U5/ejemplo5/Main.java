package ejemplo5;

//Haz un programa que haga uso del filtrado para leer caracteres apoyándose en un
//buffer de manera que se puedan leer líneas enteras de caracteres. (readLine(), fin será null).

import java.io.*;

public class Main {
    public static void main(String[] args) {


        try (BufferedReader br = new BufferedReader(new FileReader(args[0]))){
            String linea;

                while((linea = br.readLine()) != null ){

                System.out.println(linea);

            }


        }catch (FileNotFoundException e){

            System.out.println("No se ha encontrado el fichero");

        }catch (IOException e){

            System.out.println("ERROR");
        }

    }



}


