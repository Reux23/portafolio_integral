
package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.ResultSet;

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
    String sql = "INSERT INTO CONTACTO (nombre, apellido, edad, email) VALUES (?, ?, ?, ?)"; //OBJETO QUE ALMACENA LA CONSULTA SQL QUE PRETENDO EJECUTAR
    try (Connection conn = getConnection(); //APERTURA DE RECURSOS, AL USAR OBJETO DE LA CONEXION Y OBJETO DE LA CONSULTA DENTRO DEL TRY SE CIENRRAN AUTOMATICAMENTE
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
        scan.nextLine(); //ESTE ES PARA LIMPIAR EL BUFFER, YA QUE SE SALTABA LEER EL EMAIL PORQUE LA LECTURA ANTERIOR HABIA SIDO UN INT, POR ESO LIMPIO EL BUFFER ANTES DE CONTINUA A LEER EL EMAIL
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
public static void verContacto () {
    String sql = "SELECT nombre ||' '|| apellido as contacto, edad, email FROM CONTACTO WHERE email = ?";
    try (Connection conn = getConnection(); //APERTURA DE RECURSOS, AL USAR OBJETO DE LA CONEXION Y OBJETO DE LA CONSULTA DENTRO DEL TRY SE CIENRRAN AUTOMATICAMENTE
         PreparedStatement ps = conn.prepareStatement(sql)) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Por favor ingrese el email");
        String email = scan.nextLine();
        ps.setString(1, email); //seteamos el parametro ? a el guardado en email.
        //ps.executeQuery() se usa para consultas de lectura (SELECT) devuelve un objeto resultset donde la BD deposita las filas encontradas
        try (ResultSet rs = ps.executeQuery()) { //se debe importar la libreria import java.sql.ResultSet;
            
            // 3. Verificamos si existe un resultado,Cuando el ResultSet llega de la base de datos, está posicionado "antes" de la primera fila. rs.next() devuelve true si hay una fila disponible y false si no encontró nada. Por eso lo usamos dentro de un if
            if (rs.next()) {
                // Extraemos los datos por el nombre de la columna o alias
                String nombreCompleto = rs.getString("contacto");
                int edad = rs.getInt("edad");
                String correo = rs.getString("email");
                
                System.out.println("--- Contacto Encontrado ---");
                System.out.println("Nombre: " + nombreCompleto);
                System.out.println("Edad: " + edad);
                System.out.println("Email: " + correo);
            } else {
                System.out.println("No se encontró ningún contacto con el email: " + email);
            }
        }
    } catch (SQLException e) {
        System.out.println("Error al insertar contacto.");
        e.printStackTrace();
    }
}

public static void eliminarContacto () {
    String sql ="DELETE from contacto WHERE email = ?";
    try (Connection conn = getConnection(); //APERTURA DE RECURSOS, AL USAR OBJETO DE LA CONEXION Y OBJETO DE LA CONSULTA DENTRO DEL TRY SE CIENRRAN AUTOMATICAMENTE
         PreparedStatement ps = conn.prepareStatement(sql)) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese email");
        String email = scan.nextLine();
        ps.setString(1, email);
        System.out.println("contacto eliminado correctamente.");
        int filasAfectadas = ps.executeUpdate(); 
        
        if (filasAfectadas > 0) {
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("No se encontró ningún contacto con ese email.");
        }
    } catch (SQLException e) {
        System.out.println("Error al insertar contacto.");
        e.printStackTrace();
    }
}

}


