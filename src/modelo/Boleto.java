package modelo;

import enumeraciones.EstadoBoleto;
import enumeraciones.TipoBoleto;

public class Boleto {
    private int idBoleto;
    private TipoBoleto tipo;
    private double precio;
    private int cantidad;
    private EstadoBoleto estado;
    

    public Boleto(int idBoleto, TipoBoleto tipo, double precio, int cantidad, EstadoBoleto estado) {
        this.idBoleto = idBoleto;
        this.tipo = tipo;
        this.precio = precio;
        this.cantidad = cantidad;
        this.estado = estado;
    }
    

    public void bloquear() {
        this.estado = EstadoBoleto.Reservado;
    }
    
    public void vender() {
        this.estado = EstadoBoleto.Vendido;
    }

    public void liberar() {
        this.estado = EstadoBoleto.Disponible;
    }

    public void cancelar() {
        this.estado = EstadoBoleto.Cancelado;
    }

    public int getIdBoleto() { return idBoleto; }
    public TipoBoleto getTipo() { return tipo; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public EstadoBoleto getEstado() { return estado; }
}