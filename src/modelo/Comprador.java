package modelo;

import java.util.ArrayList;
import java.util.List;

public class Comprador {

    private int idComprador;
    private String nombre;
    private String correo;
    private String canalPreferido;

    private final List<Compra> compras = new ArrayList<>();                 
    private final List<Reserva> reservas = new ArrayList<>();               
    private final List<SolicitarDevolucion> solicitudes = new ArrayList<>();
    private final List<Incidente> incidentes = new ArrayList<>();           

    public Comprador(int idComprador, String nombre, String correo, String canalPreferido) {
        this.idComprador = idComprador;
        this.nombre = nombre;
        this.correo = correo;
        this.canalPreferido = canalPreferido;
    }

    public int getIdComprador() { return idComprador; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getCanalPreferido() { return canalPreferido; }
    public List<Compra> getCompras() { return compras; }
    public List<Reserva> getReservas() { return reservas; }
    public List<SolicitarDevolucion> getSolicitudes() { return solicitudes; }   
    public List<Incidente> getIncidentes() { return incidentes; }
}
