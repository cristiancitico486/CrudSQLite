/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudsqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author Cristian David Campo Sanchez
 */
public class CConexion {
    Connection conectar= null;
    
    String bd = "BDUsuarios.db";
    String cadena = "jdbc:sqlite:"+System.getProperty("user.dir")+"/"+bd;
    
    public Connection establecerConexion(){
        Connection conectar = null;
        try{
            Class.forName("org.sqlite.JDBC");
            conectar = DriverManager.getConnection(cadena);
            JOptionPane.showMessageDialog(null,"BD Conectada");
        } catch(Exception e){
            JOptionPane.showMessageDialog(null,"BD NO Conectada" + e.toString());
        }
        return conectar;
    }
    public void cerrarConexion(){
        try{
            if(conectar!=null){
                conectar.close();
                 JOptionPane.showMessageDialog(null,"BD cerrada correctamente");
            }
        } catch(Exception e){
            JOptionPane.showMessageDialog(null,"BD NO cerrcada correctamente" + e.toString());
        }
    }
    
}
