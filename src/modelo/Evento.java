package modelo;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    private int idEvento;
    private String nombre;
    private String descripcion;
    private String tipoMusica;
    private String estado;
    private String artista;
    private List<Funcion> funciones = new ArrayList<>();

    public Evento(int idEvento, String nombre, String descripcion, String tipoMusica, String estado, String artista) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipoMusica = tipoMusica;
        this.estado = estado;
        this.artista = artista;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public int getIdEvento() { return idEvento; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getTipoMusica() { return tipoMusica; }
    public String getEstado() { return estado; }
    public String getArtista() { return artista; }
    public List<Funcion> getFunciones() { return funciones; }
}