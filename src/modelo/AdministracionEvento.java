package modelo;

import java.util.ArrayList;
import java.util.List;

public class AdministracionEvento {

    private int idAdministrador;
    private String nombre;

    private final List<AgenteSoporte> agentes = new ArrayList<>();  
    private final List<Evento> eventos = new ArrayList<>();         

    public AdministracionEvento(int idAdministrador, String nombre) {
        this.idAdministrador = idAdministrador;
        this.nombre = nombre;
    }

    public void recibirIncidente(Incidente incidente) {
        if (incidente != null) {
            incidente.dejarPendiente();
        }
    }

    public void resolverIncidente(Incidente incidente) {
        if (incidente != null) {
            incidente.resolver();
        }
    }

    public int getIdAdministrador() { return idAdministrador; }
    public String getNombre() { return nombre; }
    public List<AgenteSoporte> getAgentes() { return agentes; }
    public List<Evento> getEventos() { return eventos; }
}

