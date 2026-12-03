package ejemplo6;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        System.out.println(args[0]);

        File miDirectorio = new File(args[0]);

        System.out.println("Es un directorio? "+ miDirectorio.isDirectory());
        System.out.println("Es un fichero? "+miDirectorio.isFile());

        String nombreFichero = "tonteria.dat";

        System.out.println();

    }
}
