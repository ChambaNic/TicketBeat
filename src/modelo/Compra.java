package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import enumeraciones.EstadoCompra;  

public class Compra {

    private int idCompra;
    private LocalDateTime fecha;
    private double total;
    private EstadoCompra estado;

    private final Comprador comprador;
    private final List<Boleto> boletos;  
    private Pago pago;                                       

    public Compra(int idCompra, LocalDateTime localDateTime, double d, EstadoCompra pendiente, Comprador comprador) {
        this.idCompra = idCompra;
        this.comprador = comprador;
        this.boletos = new ArrayList<>();
        this.fecha = localDateTime;
        this.estado = pendiente;
        this.total = 0.0;
    }

    public double calcularTotal() {
        double suma = 0.0;
        for (Boleto boleto : boletos) {
            suma += boleto.getPrecio() * boleto.getCantidad();
        }
        if (suma > 0) {  
        this.total = suma;
        }
        return this.total;
    }

    public void confirmarCompra() {
        this.estado = EstadoCompra.CONFIRMADA;
        System.out.println("Compra #" + idCompra + " confirmada correctamente por un total de $" + total);
    }

    public void cancelarCompra() {
        this.estado = EstadoCompra.CANCELADA;
        System.out.println("La compra #" + idCompra + " ha sido cancelada.");
    }

    public List<Boleto> generarBoletos() {
        for (Boleto boleto : boletos) {
            boleto.vender();
        }
        return this.boletos;
    }

    public int getIdCompra() { return idCompra; }
    public LocalDateTime getFecha() { return fecha; }
    public double getTotal() { return total; }
    public EstadoCompra getEstado() { return estado; }
    public Comprador getComprador() { return comprador; }
    public List<Boleto> getBoletos() { return boletos; }
    public Pago getPago() { return pago; }

}
