package exercicios.desafio4;

public class Ingresso {
    protected double valor;
    protected String nomeFilme;
    protected String legendado;
    protected String dublado;

    public Ingresso(double valor, String nomeFilme) {
        this.valor = valor;
        this.nomeFilme = nomeFilme;
    }

    public double getValor() {
        return valor;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setLegendado(String legendado) {
        this.legendado = legendado;
    }

    public void setDublado(String dublado) {
        this.dublado = dublado;
    }

    public String getLegendado() {
        return legendado;
    }

    public String getDublado() {
        return dublado;
    }
}
