/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectojava;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
/**
 *
 * @author hilar
 */
public class ProyectoJava {

  public static void main(String[] args) {
    System.out.println("===Probando conexion a la base de datos de sql server===");
    Connection cn = Conexion.getConexion();
    if(cn != null){
         System.out.println("Estado: Conectado y listo para trabajar");
        }else{
         System.out.println("Estado: No se pudo tener contacto con la DB");
        }
    PreparedStatement psInsertar = null;
    PreparedStatement psSeleccionar = null;
    ResultSet rs = null;
    Scanner teclado = new Scanner(System.in);
    int opcion;
    
    try{
        do {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Insertar alumno");
        System.out.println("2. Consultar alumnos");
        System.out.println("3. Actualizar alumno");
        System.out.println("4. Eliminar alumno");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");

    opcion = teclado.nextInt();
    teclado.nextLine();
    
    switch (opcion) {
    case 1:

    System.out.println("\n1 Insertando un nuevo alumno");
         
    String sqlInsert = "INSERT INTO Alumnos(nombre, correo) VALUES(?,?)";
    psInsertar = cn.prepareStatement(sqlInsert);
         
    System.out.print("Ingrese el nombre: ");
    String nombreAlumno = teclado.nextLine();

    System.out.print("Ingrese el correo: ");
    String correoAlumno = teclado.nextLine();

    psInsertar.setString(1, nombreAlumno);
    psInsertar.setString(2, correoAlumno);
         
    int filasAfectadas = psInsertar.executeUpdate();
    if (filasAfectadas > 0){
    System.out.println("Alumno ingresado exitosamente");
    }
    break;

    case 2:
    String sqlSelect = "SELECT id, nombre, correo FROM Alumnos ORDER BY id ASC";    
    System.out.println("\n2 Consultando en la Tabla Alumnos");
        
    psSeleccionar = cn.prepareStatement(sqlSelect);
    rs = psSeleccionar.executeQuery();
    System.out.println("\n=====================================");
    System.out.println("ID     |    Nombre       |       Correo");
    System.out.println("=======================================");
        
    while(rs.next()){
    int id = rs.getInt("id");
    String nombre = rs.getString("nombre");
    String correo = rs.getString("correo");

    System.out.printf("%-3d | %-20s | %s\n", id, nombre, correo);
    System.out.println("========================================");     
}
    break;
    case 3:
    System.out.print("Ingrese el ID del alumno a actualizar: ");
    int idActualizar = teclado.nextInt();
    teclado.nextLine();

    System.out.print("Ingrese el nuevo nombre: ");
    String nuevoNombre = teclado.nextLine();

    System.out.print("Ingrese el nuevo correo: ");
    String nuevoCorreo = teclado.nextLine();

    String sqlUpdate = "UPDATE Alumnos SET nombre = ?, correo = ? WHERE id = ?";
    PreparedStatement psActualizar = cn.prepareStatement(sqlUpdate);

    psActualizar.setString(1, nuevoNombre);
    psActualizar.setString(2, nuevoCorreo);
    psActualizar.setInt(3, idActualizar);

    if (psActualizar.executeUpdate() > 0) {
        System.out.println("Alumno actualizado exitosamente");
    } else {
        System.out.println("Alumno no encontrado");
    }

    psActualizar.close();
    break;
    
    case 4:
    System.out.print("Ingrese el ID del alumno a eliminar: ");
    int idEliminar = teclado.nextInt();
    teclado.nextLine();

    String sqlDelete = "DELETE FROM Alumnos WHERE id = ?";
    PreparedStatement psEliminar = cn.prepareStatement(sqlDelete);

    psEliminar.setInt(1, idEliminar);

    if (psEliminar.executeUpdate() > 0) {
        System.out.println("Alumno eliminado exitosamente");
    } else {
        System.out.println("Alumno no encontrado");
    }

    psEliminar.close();
    break;
    
    case 5:
    System.out.println("Saliendo del programa...");
    break;

default:
    System.out.println("Opcion no valida");
    break;
    } 
        } while (opcion != 5);   
        }catch(SQLException e){
         System.err.println("Error en la verificacion"+ e.getMessage());
        }finally{
                Conexion.cerrarConexion();
                }
    }
}
