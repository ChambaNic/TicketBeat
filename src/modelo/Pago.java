package modelo;

import java.time.LocalDateTime;

import interfaces.IPagador;


public class Pago {

    private int idPago;
    private double monto;
    private LocalDateTime fecha;
    private String estado;
    private IPagador pagador;


    public Pago(int idPago, double monto, LocalDateTime fecha, String estado, IPagador pagador) {
        this.idPago = idPago;
        this.monto = monto;
        this.fecha = fecha;
        this.estado = estado;
        this.pagador = pagador;
    }

    public boolean procesarPago() {
        boolean aprobado = pagador != null && pagador.pagar(this.monto);
        this.estado = aprobado ? "Aprobado" : "Rechazado";
        return aprobado;
    }

    public boolean reembolsar() {
        this.estado = "Cancelado";
        System.out.println("Se ha realizado un reembolso de $" + monto + ".");
        return true;
    }

    public int getIdPago() { return idPago; }
    public double getMonto() { return monto; }
    public LocalDateTime getFecha() { return fecha; }
    public String getEstado() { return estado; }
}
