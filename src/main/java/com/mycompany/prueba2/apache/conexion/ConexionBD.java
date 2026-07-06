package com.mycompany.prueba2.apache.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
   private static final String URL = "jdbc:mysql://127.0.0.1:3306/db_vetpetzoo";
   
   private static final String USER = "root";
   
   private static final String PASSWORD = "natts";
   
   static {
       
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");
           System.out.println("Driver de MySQL cargado correctamente:");
           
       } catch (ClassNotFoundException e) { 
           System.out.println("Error: no se encontró el driver de MySQL.");
           e.printStackTrace();
           
       }
       
   }
   
public static Connection obtenerConexion() throws SQLException {
    return DriverManager.getConnection(URL,USER,PASSWORD);
}
    
}
