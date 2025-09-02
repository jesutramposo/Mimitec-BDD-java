import java.sql.*;


public class ConexionBDD {
    public static void main(String[] args){}


    public static Connection getConnection(String usuario, String cont) throws SQLException{

        // propiedades de la base de datos
        String host = "127.0.0.1";
        String user = usuario;
        String password = cont;
        int port = 3306;
        String BDD = "mimitec";
        boolean ssl = false;

        // para que si hay algun problema nos lo diga
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.print("Libreria no encontrada: " + e.getMessage());
        }

        String url = String.format("jdbc:mysql://%s/%s?user=%s&password=%s&useSSL=%b", host, BDD, user, password, ssl);
        //conexion = DriverManager.getConnection(url, user, password);


        return DriverManager.getConnection(url);
    }
}
