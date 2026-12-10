package ejemplo2;

import primerasgui.EscuchadorBoton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {

    public Ventana(){

        setSize(200,200);
        setLayout(new FlowLayout());

        JLabel lblNombre = new JLabel("Como te llamas)");
        add(lblNombre);

        JTextField txtNombre = new JTextField(10);
        add(txtNombre);

        JButton btnSaluda = new JButton("Saluda");
        btnSaluda.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){

                JOptionPane.showMessageDialog(null,"Hola" + txtNombre);

            }
        });
        add(btnSaluda);

        setVisible(true);

    }

}
