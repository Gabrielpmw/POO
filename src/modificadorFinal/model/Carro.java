package modificadorFinal.model;

public class Carro {
    private String modelo;
    public static final double VELOCIDADE_LIMITE = 250.0;
    public final Comprador COMPRADOR = new Comprador("Ricardo", 21);

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Comprador getCOMPRADOR() {
        return COMPRADOR;
    }
}
