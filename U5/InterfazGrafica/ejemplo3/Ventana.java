package ejemplo3;

import primerasgui.EscuchadorBoton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {

    public Ventana(){



        setLayout(new FlowLayout());

        setSize(700,300);

        JLabel lblPregunta = new JLabel("Como te llamas?");
        JTextField txtNom = new JTextField(10);
        JButton btnFormal = new JButton("Saludo formal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        btnFormal.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent ae) {

                String nombre = txtNom.getText();

                JOptionPane.showMessageDialog(null,"Ilustrisimo " + nombre);

            }
        });
        JButton btnInformal = new JButton("Saludo informal");
        btnInformal.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent ae) {

                String nombre = txtNom.getText();

                JOptionPane.showMessageDialog(null,"Que puess " + nombre);

            }
        });

        add(lblPregunta);
        add(txtNom);
        add(btnFormal);
        add(btnInformal);

        setVisible(true);

    }

}
