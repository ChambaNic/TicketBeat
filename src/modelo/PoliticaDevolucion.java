package modelo;

import interfaces.IPoliticaDevolucion;

public class PoliticaDevolucion implements IPoliticaDevolucion {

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

    @Override
    public boolean esDevolucionPermitida() {
        return permiteDevolucion;
    }

    @Override
    public boolean esIntercambioPermitido() {
        return permiteIntercambio;
    }

    public int getIdPolitica() { return idPolitica; }
    public int getPlazoDias() { return plazoDias; }
}
