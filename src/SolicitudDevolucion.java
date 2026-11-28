import java.time.LocalDateTime;

import enumeraciones.TipoBoleto;
import modelo.Boleto;
import modelo.Compra;
import modelo.Comprador;


public class SolicitudDevolucion {

    private int idSolicitud;
    private String motivo;
    private String tipoSolicitud;
    private String estado;
    private LocalDateTime fechaSolicitada;
    private TipoBoleto opcionSeleccionada;

    private final Comprador comprador;
    private Compra compra;
    private Boleto boleto;

    public SolicitudDevolucion(int idSolicitud, String motivo, String tipoSolicitud, String estado, LocalDateTime fechaSolicitada, Comprador comprador) {
        this.comprador = comprador;
        this.idSolicitud = idSolicitud;
        this.motivo = motivo;
        this.tipoSolicitud = tipoSolicitud;
        this.estado = estado;
        this.fechaSolicitada = fechaSolicitada;
    }

    public void crearSolicitud() {
        this.estado = "Pendiente";
    }

    public void registrarOpcion(TipoBoleto opcion) {
        this.opcionSeleccionada = opcion;
    }

    public int getIdSolicitud() { return idSolicitud; }
    public String getMotivo() { return motivo; }
    public String getTipoSolicitud() { return tipoSolicitud; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaSolicitada() { return fechaSolicitada; }
    public TipoBoleto getOpcionSeleccionada() { return opcionSeleccionada; }
    public Comprador getComprador() { return comprador; }
    public Compra getCompra() { return compra; }
    public Boleto getBoleto() { return boleto; }
}
