package ejemplo8;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) {

        try (PrintWriter pw = new PrintWriter("/home/estudiante/ejemplo9.txt")){

            for (int i = 0 ; i< 10; ++i){


                pw.format("Un numero con dos decimales es: %.2f ", Math.random());
                pw.println();
            }

        }catch (FileNotFoundException e){

            System.out.println("No se ha podido escribir");
        }


    }
}
