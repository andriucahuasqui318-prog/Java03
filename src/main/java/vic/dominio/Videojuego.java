package vic.dominio;

public class Videojuego {
    private int id;
    private String nombre;
    private String plataforma;
    private double precio;

    public Videojuego() {}

    public Videojuego(int id, String nombre, String plataforma, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Detalle: " + plataforma + " | Precio: $" + precio;
    }
}
