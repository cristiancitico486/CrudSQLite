package com.mycompany.crudsqlite;
import javax.swing.JFrame;
/**
 *
 * @author Cristian David Campo Sanchez
 */
public class CrudSQLite {

    public static void main(String[] args) {
        FormPrincipal objetoFormulario = new FormPrincipal();
        objetoFormulario.setVisible(true);
        
         JFrame frame = new JFrame("Sistema Usuarios");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new FormPrincipal());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
