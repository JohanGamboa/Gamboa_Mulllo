import java.util.LinkedList;
import java.util.Queue;

public class Compra {
    private String ruta;
    public String cedula;
    public int boletos;
    public String nombre;
    private int preciofinal;

    public Compra(String ruta, String nombre, String cedula, int boletos) {
        this.ruta = ruta;
        this.nombre = nombre;
        this.cedula = cedula;
        this.boletos = boletos;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getBoletos() {
        return boletos;
    }

    public void setBoletos(int boletos) {
        this.boletos = boletos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Compra{" +
                "ruta='" + ruta + '\'' +
                ", cedula='" + cedula + '\'' +
                ", boletos=" + boletos +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
