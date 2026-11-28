package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Reserva {

    private int idReserva;
    private LocalDateTime fechaReserva;
    private LocalDateTime fechaExpiracion;
    private String estado;
    private int cantidadBoletos;

    private final Comprador comprador;
    private final List<Boleto> boletos = new ArrayList<>();  // 0..*

    
    public Reserva(int idReserva, LocalDateTime fechaReserva, LocalDateTime fechaExpiracion, String estado, int cantidadBoletos, Comprador comprador) {
    this.idReserva = idReserva;
    this.fechaReserva = fechaReserva;
    this.fechaExpiracion = fechaExpiracion;
    this.estado = estado;
    this.cantidadBoletos = cantidadBoletos;
    this.comprador = comprador;
}

    public boolean crearReserva(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        this.cantidadBoletos = cantidad;
        this.estado = "Activa";
        return true;
    }

    public void expirarReserva() {
        this.estado = "Expirada";
    }

    public int getIdReserva() {
        return idReserva;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }

    public String getEstado() {
        return estado;
    }

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public List<Boleto> getBoletos() {
        return Collections.unmodifiableList(boletos);
    }

    public Comprador getComprador() {
        return comprador;
    }

}
