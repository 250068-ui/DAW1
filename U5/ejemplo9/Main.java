package ejemplo9;

import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el numero del fichero");



        String nomFichero = sc.nextLine();

        File f = new File(nomFichero);

        if (f.exists()){

            System.out.println("Existe");
        }else {

            System.out.println("No existe");
        }

    }

}
