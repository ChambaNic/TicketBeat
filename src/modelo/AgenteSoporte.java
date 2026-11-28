package modelo;


public class AgenteSoporte {

    private int idAgente;
    private String nombre;

    private AdministracionEvento administracion;

    public AgenteSoporte(int idAgente, String nombre) {
        this.idAgente = idAgente;
        this.nombre = nombre;
    }

    public void atenderIncidente(Incidente incidente) {
        if (incidente != null) {
            incidente.resolver();
        }
    }

    public void escalarIncidente(Incidente incidente) {
        if (incidente != null) {
            incidente.escalar();
        }
    }

    public int getIdAgente()                       { return idAgente; }
    public String getNombre()                      { return nombre; }
    public AdministracionEvento getAdministracion(){ return administracion; }
}
