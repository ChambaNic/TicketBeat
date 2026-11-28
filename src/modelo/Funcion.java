package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Funcion {
    private int idFuncion;
    private LocalDateTime fecha;
    private String localidad;
    private String estado;
    private List<Boleto> boletos;

    public Funcion(int idFuncion, LocalDateTime fecha, String localidad, String estado) {
        this.idFuncion = idFuncion;
        this.fecha = fecha;
        this.localidad = localidad;
        this.estado = estado;
        this.boletos = new ArrayList<>();
    }

    public boolean verificarDisponibilidad(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        return cantidad <= boletos.size();
    }

    public void actualizarCupo(int cantidad) {
        if (cantidad >= 0 && cantidad <= boletos.size()) {
            for (int i = 0; i < cantidad; i++) {
                boletos.get(i).bloquear();
            }
        }
    }

    public int getIdFuncion() { return idFuncion; }
    public LocalDateTime getFecha() { return fecha; }
    public String getLocalidad() { return localidad; }
    public String getEstado() { return estado; }
    public List<Boleto> getBoletos() { return boletos; }
}
