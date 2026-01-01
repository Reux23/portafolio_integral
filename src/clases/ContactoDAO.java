
package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class ContactoDAO {
    public static Connection getConnection(){
        Connection connect = null;
        try {
            String url = "jdbc:oracle:thin:@localhost:1521:XE";
            String user = "system";
            String password = "ben002300";

            connect = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa a Oracle.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos.");
            e.printStackTrace();
        }
        return connect;
    }
    
public static void agregarContacto() {
    
    String sql = "INSERT INTO CONTACTO (nombre, apellido, edad, email) VALUES (?, ?, ?, ?)";

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese nombre");
        String nombre = scan.nextLine();
        ps.setString(1, nombre);
        System.out.println("Ingrese Apellido");
        String apellido = scan.nextLine();
        ps.setString(2, apellido);
        System.out.println("Ingrese Edad");
        int edad = scan.nextInt();
        ps.setInt(3, edad);
        scan.nextLine();
        System.out.println("Ingrese Email");
        String email = scan.nextLine();
        ps.setString(4, email);
        ps.executeUpdate();
        System.out.println("contacto insertado correctamente.");
    } catch (SQLException e) {
        System.out.println("Error al insertar contacto.");
        e.printStackTrace();
    }
}
    
}


