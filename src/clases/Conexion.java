
package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection getConnection(){
        Connection connect = null;
        try {
            String url = "jdbc:oracle:thin:@localhost:1521:XE";
            String user = "system";
            String password = "ben002300";

            connect = DriverManager.getConnection(url, user, password);
            System.out.println("Conexión exitosa a Oracle.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos.");
            e.printStackTrace();
        }
        return connect;
    }


   
} 
