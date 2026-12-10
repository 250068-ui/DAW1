package primerasgui;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame marco = new JFrame("Mi primer GUI");
        marco.setSize(300,300);
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel jLBLMensaje = new JLabel("Quien eres?");

        JButton miBoton = new JButton("Arsenii");
        miBoton.addActionListener(new EscuchadorBoton());
        miBoton.setSize(60,60);
        marco.add(miBoton);

        JButton miBoton2 = new JButton("David");
        miBoton2.addActionListener(new EscuchadorBoton());
        miBoton2.setSize(60,60);
        marco.add(miBoton2);

        JButton miBoton3 = new JButton("Mario");
        miBoton3.addActionListener(new EscuchadorBoton());
        miBoton3.setSize(60,60);
        marco.add(miBoton3);

        JButton miBoton4 = new JButton("Gabriel");
        miBoton4.addActionListener(new EscuchadorBoton());
        miBoton4.setSize(60,60);
        marco.add(miBoton4);

        JButton miBoton5 = new JButton("Fran");
        miBoton5.addActionListener(new EscuchadorBoton());
        miBoton5.setSize(60,60);
        marco.add(miBoton5);


        marco.setVisible(true);



    }
}
