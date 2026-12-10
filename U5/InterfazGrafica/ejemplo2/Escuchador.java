package ejemplo2;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Escuchador implements ActionListener {


    public void actionPerformed(ActionEvent ae) {

        JOptionPane.showMessageDialog(null, "Hola");

    }
}
