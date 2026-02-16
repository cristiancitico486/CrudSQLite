/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudsqlite;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Cristian David Campo Sanchez
 */
public class CUsuarios {
        public void mostrarUsuarios(JTable tablaUsuarios){
            CConexion objetoconexion = new CConexion();
            
            DefaultTableModel modelo = new DefaultTableModel();
            
            String sql= "";
            
            modelo.addColumn("Cedula");
            modelo.addColumn("Nombres");
            modelo.addColumn("Apellidos");
            modelo.addColumn("Rol");
            modelo.addColumn("Correo");
            
            tablaUsuarios.setModel(modelo);
            
            sql = "SELECT * FROM USUARIOS";
            
            String[] datos = new String[5];
            Statement st;
            try{
             st = objetoconexion.establecerConexion().createStatement();
             ResultSet rs = st.executeQuery(sql);
             
             while(rs.next()){
                 datos[0]=rs.getString(1);
                 datos[1]=rs.getString(2);
                 datos[2]=rs.getString(3);
                 datos[3]=rs.getString(4);
                 datos[4]=rs.getString(5);
                 
                 modelo.addRow(datos);
                 
                 
             }
             
             tablaUsuarios.setModel(modelo);
             
            }catch(Exception e){
                JOptionPane.showMessageDialog(null,"Error al mostrar,"+ e.toString());
            }
            
            finally{
                objetoconexion.cerrarConexion();
            }
            
            
            
            
        }
        public void insertarUsuario(JTextField nombres,JTextField apellidos,JTextField rol,JTextField correo){
            CConexion objetoConexion = new CConexion();
        
            String consulta = "insert into usuarios(Nombres,Apellidos,Rol,Correo) values (?,?,?,?)";
            
            try{
                PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);
                ps.setString(1, nombres.getText());
                ps.setString(2, apellidos.getText());
                ps.setString(3, rol.getText());
                ps.setString(4, correo.getText());
                
                ps.execute();
                JOptionPane.showMessageDialog(null,"Se guardo bien" );
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"No se guardo bien"+e.toString());
        }
        finally{
                objetoConexion.cerrarConexion();
            }
        }       
        public void seleccionarUsuario(JTable tablaUsuarios,JTextField cedula,JTextField nombres,JTextField apellidos,JTextField rol,JTextField correo){
            
            try {
                int fila = tablaUsuarios.getSelectedRow();
                
                if (fila>0) {
                    cedula.setText(tablaUsuarios.getValueAt(fila,0).toString());
                    nombres.setText(tablaUsuarios.getValueAt(fila,1).toString());
                    apellidos.setText(tablaUsuarios.getValueAt(fila,2).toString());
                    rol.setText(tablaUsuarios.getValueAt(fila,3).toString());
                    correo.setText(tablaUsuarios.getValueAt(fila,4).toString());
                }
                else{
                    JOptionPane.showMessageDialog(null,"No se pudo seleciconar");
                }
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,"Error de seleccion"+e.toString());
            }
        }
        public void modificarUsuario(JTextField cedula,JTextField nombres,JTextField apellidos,JTextField rol,JTextField correo){
            CConexion objetoConexion = new CConexion();
        
            String consulta = "update usuarios set Nombres=?,Apellidos=?,Rol=?,Correo=? WHERE Cedula=?;";
            
            try{
                PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);
                ps.setString(1, nombres.getText());
                ps.setString(2, apellidos.getText());
                ps.setString(3, rol.getText());
                ps.setString(4, correo.getText());
                ps.setString(5, cedula.getText());
                
                ps.execute();
                JOptionPane.showMessageDialog(null,"Se modifico bien" );
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"No se modifico bien"+e.toString());
        }
        finally{
                objetoConexion.cerrarConexion();
            }
        }
        public void eliminarUsuario(JTextField cedula){
            CConexion objetoConexion = new CConexion();
        
            String consulta = "DELETE FROM usuarios WHERE Cedula=?";
            
            try{
                PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);
           
                ps.setString(1, cedula.getText());
                
                ps.execute();
                JOptionPane.showMessageDialog(null,"Se elimnino bien" );
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"No se elimino bien"+e.toString());
        }
        finally{
                objetoConexion.cerrarConexion();
            }
        }
}
