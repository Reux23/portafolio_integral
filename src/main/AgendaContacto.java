package main;

import clases.Conexion;
import java.util.Scanner;

public class AgendaContacto {
    
 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcion;
        System.out.println("Bienvenido a tu agenda de contactos!");
        Conexion.getConnection();
        do {
            System.out.println(
                "1. Agregar contacto\n" +
                "2. Ver Contacto\n" +
                "3. Editar Contacto\n" +
                "4. Eliminar Contacto\n" +
                "5. Salir"
            );
            
            System.out.println("Elije una opcion");
            opcion = scan.nextInt();
            
            switch (opcion) {
                
                case 1: 
                    
                    System.out.println("metodo para agregar contacto");
                    break;
                case 2: 
                    
                    System.out.println("metodo para ver un contacto");
                    break;
                case 3: 
                    
                    System.out.println("metodo para editar contacto");
                    break;
                case 4: 
                    
                    System.out.println("metodo para eliminar un contacto");
                    break;    
                case 5: 
                    
                    System.out.println("Saliendo de tu agenda, Hasta Luego!!!");
                    break;    
            }
            
        } while (opcion != 5);
    }
    
}
