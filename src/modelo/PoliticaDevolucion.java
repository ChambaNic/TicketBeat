package modelo;


public class PoliticaDevolucion {

    private int idPolitica;
    private int plazoDias;
    private boolean permiteDevolucion;
    private boolean permiteIntercambio;

    public PoliticaDevolucion(int idPolitica, int plazoDias,boolean permiteDevolucion, boolean permiteIntercambio) {
        this.idPolitica = idPolitica;
        this.plazoDias = plazoDias;
        this.permiteDevolucion = permiteDevolucion;
        this.permiteIntercambio = permiteIntercambio;
    }
    
    public boolean esDevolucionPermitida() {
        return permiteDevolucion;
    }

    public boolean esIntercambioPermitido() {
        return permiteIntercambio;
    }

    public int getIdPolitica() { return idPolitica; }
    public int getPlazoDias() { return plazoDias; }
    
}
