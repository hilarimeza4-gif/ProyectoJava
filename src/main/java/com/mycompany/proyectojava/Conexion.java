/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectojava;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
       
/**
 *
 * @author hilar
 */
public class Conexion {
private static final String URL = "jdbc:sqlserver://localhost:1433;" 
        + "databaseName=Avanzada1;" 
        + "encrypt=true;" 
        + "trustServerCertificate=true;";

private static final String USER = "sa";
private static final String PASSWORD ="TU_CONTRASEÑA";

private static Connection conexion = null;

private Conexion(){}

public static Connection getConexion(){
try{
    if(conexion == null || conexion.isClosed()){
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
     conexion = DriverManager.getConnection(URL, USER, PASSWORD);
     System.out.print("-> Conexion Exitosa!!!!");
    }
}catch(ClassNotFoundException e){
 System.err.println("Error no se encontro el driver"+e.getMessage());
}catch(SQLException e){
 System.err.println("Error de SQL al conectar a la base de datos"+ e.getMessage());
}
return conexion;
}
public static void cerrarConexion(){
    try{
        if(conexion != null && !conexion.isClosed()){
            conexion.close();
            System.out.println("->Conexion con SQL server es cerrada");
        }
    }catch(SQLException e){
        System.err.println("Error al cerrar la conexion"+ e.getMessage());
    }
}
}
