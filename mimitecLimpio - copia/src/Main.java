import java.util.*;
import java.sql.*;


public class Main {

    private static Connection conexion;
    private static CallableStatement cstm;
    private static ResultSet rs;
    private static PreparedStatement instancia;
    
    public static void main(String[] args) {
        

        // ingreso de datos, user = root , cont = ""
        Scanner in = new Scanner(System.in);
        System.out.println("dame el usuario: ");
        String usuario = in.nextLine();
        System.out.println("dame la contrasenia");
        String cont = in.nextLine();


        System.out.println("hola si estamos intentando conectar a la base de datos");
        // manejo de errores
        try {
        
            conexion = ConexionBDD.getConnection(usuario, cont);
            System.out.println("conexion exitosa");
        
        } catch (SQLException e) {
        
            System.out.println("error: " + e.getMessage());
            System.exit(1); // que picante soy con este manejo de excepcion ashe
        
        }
    }
    
}
