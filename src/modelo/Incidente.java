package modelo;

import java.time.LocalDateTime;

public class Incidente {

    private int idIncidente;
    private String descripcion;
    private LocalDateTime fechaReporte;
    private String estado;
    private String solucion;

    private final Comprador comprador;
    private Reserva reserva;

    public Incidente(int idIncidente, String descripcion, LocalDateTime fechaReporte, String estado, String solucion, Comprador comprador) {
        this.idIncidente = idIncidente;
        this.descripcion = descripcion;
        this.fechaReporte = fechaReporte;
        this.comprador = comprador;
        this.estado = estado;
        this.solucion = solucion;
    }

    public void resolver() {
        this.estado = "Resuelto";
    }

    public void escalar() {
        this.estado = "Escalado";
    }

    public void dejarPendiente() {
        this.estado = "Pendiente";
    }

    public void operation() {
    }

    public int getIdIncidente() { return idIncidente; }
    public String getDescripcion() { return descripcion; }
    public LocalDateTime getFechaReporte() { return fechaReporte; }
    public String getEstado() { return estado; }
    public String getSolucion() { return solucion; }
    public Comprador getComprador() { return comprador; }
    public Reserva getReserva() { return reserva; }
}
