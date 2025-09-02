import java.util.*;
import java.sql.*;


public class Clientes {

    // atributos de conexion de base de datos por las dudas
    private static Connection conexion;
    private static CallableStatement cstm;
    private static ResultSet rs;
    private static PreparedStatement instancia;


    // atributos de clase
    private int id;
    private String nombre;
    private String apellido;
    private int numCel;
    private int dni;
    private String mail;
    private int idPostal;
    private String direccion;


    public static void main(String[] args) {}
    

    // constructores
    public Clientes(){}

    public Clientes(int id, String nombre, String apellido, int numCel,
        int dni, String mail, int idPostal, String direccion)
        {
            this.id = id;
            this.nombre = nombre;
            this.apellido = apellido;
            this.numCel = numCel;
            this.dni = dni;
            this.mail = mail;
            this.idPostal = idPostal;
            this.direccion = direccion;
        }
    
    
    
    // setters y getters (virgi acortame esto)
    
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getNumCel() {
        return numCel;
    }
    public void setNumCel(int numCel) {
        this.numCel = numCel;
    }

    public int getDni() {
        return dni;
    }
    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getMail() {
        return mail;
    }
    public void setMail(String mail) {
        this.mail = mail;
    }

    public int getIdPostal() {
        return idPostal;
    }
    public void setIdPostal(int idPostal) {
        this.idPostal = idPostal;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


    // metodos de la clase (preguntar a los profes si lo ven bien)

    //listar clientes
    public static List<Clientes> getClientes(String usuario, String cont){

        List<Clientes> listaClientes = new ArrayList<>();

        // donde buscar usando php
        String sql = "SELECT * FROM clientes";

        try {

            // logica para obtener los datos de la tabla
            conexion = ConexionBDD.getConnection(usuario, cont);
            cstm = conexion.prepareCall(sql);
            rs = cstm.executeQuery();

            // aca vamos a instanciar los clientes, agregar en el main logica de 

            while(rs.next()){


                Clientes cliente = new Clientes();

                // una cosa muy piola de java es que podemos pasar el row o....
                // LA VARIABLE QUE DESEAMOS TRAER!!!!!!! nos ahorramos de poner 0, 1, 2etc...

                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setNumCel(rs.getInt("numero_tel"));
                cliente.setMail(rs.getString("mail"));
                cliente.setIdPostal(rs.getInt("id_codigo_postal"));
                cliente.setDireccion(rs.getString("direccion"));

                listaClientes.add(cliente);

            }


        } catch (SQLException e) {
        
            System.out.println("error: " + e.getMessage());
            System.exit(1);
        
        } finally{

            try {

                // a veces tiraba error de que era nulo y se rompia todo asique si es nulo jamas fue abierto
                if (rs != null) rs.close();
                if (cstm != null) cstm.close();
                if (conexion != null) conexion.close();


            } catch (SQLException e) {
            
                System.out.println("error: " + e.getMessage());
                System.exit(1);
            
            }
        }


        return listaClientes;
    }


    // me quedo largo pero bueno no me pinta poner inputs aca xd
    // preguntar si puedo pasar un objeto como argumento de funcion
    public static void AltaCliente(String usuario, String cont, String nombre, String apellido, int numCel,
        int dni, String mail, int idPostal, String direccion){

        String sql = "INSERT INTO clientes (nombre, apellido, numero_tel, dni, mail, id_codigo_postal, direccion) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            conexion = ConexionBDD.getConnection(usuario, cont);
            instancia = conexion.prepareCall(sql);

            Clientes cliente = new Clientes();
            cliente.setNombre(nombre);
            cliente.setApellido(apellido);
            cliente.setNumCel(numCel);
            cliente.setDni(dni);
            cliente.setMail(mail);
            cliente.setIdPostal(idPostal);
            cliente.setDireccion(direccion);

            // logica de insercion de de un nuevo cliente
            instancia.setString(1, cliente.getNombre());
            instancia.setString(2, cliente.getApellido());
            instancia.setInt(3, cliente.getNumCel());
            instancia.setInt(4, cliente.getDni());
            instancia.setString(5, cliente.getMail());
            instancia.setInt(6, cliente.getIdPostal());
            instancia.setString(7, cliente.getDireccion());

            int filainsertada = instancia.executeUpdate();

            if (filainsertada > 0 ){
                System.out.println("cliente guardado!!!!");
            } else{
                System.out.println("algo ocurrio!! llamar a jesuTecnico");
            }

        } catch (SQLException e) {
            System.out.println("error: " + e.getMessage());
            System.exit(1);
        }

    }


}
