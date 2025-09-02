public class Producto {


    // atributos de la clase
    int id;
    String marca;
    String modelo;
    String version;
    double precio;
    int id_producto;
    public static void main(String[] args) {}


    // constructores
    public Producto(){}

    public Producto(int id, String marca, String modelo, String version, double precio, int id_producto){
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.version = version;
        this.precio = precio;
        this.id_producto = id_producto;

    }

    //setters y getters

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getVersion() {
        return version;
    }
    public void setVersion(String version) {
        this.version = version;
    }

    public double getPecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_Producto(int id){
        this.id_producto = id;
    }

    // metodos

    
}
