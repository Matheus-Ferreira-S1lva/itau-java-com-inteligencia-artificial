package exercicios.desafio4;

public class Familia extends Ingresso {
    protected int quantidade;

    public Familia(double valor, String nomeFilme, int quantidade) {
        super(valor, nomeFilme);
        this.quantidade = quantidade;
    }

    @Override
    public double getValor() {
        double total = super.getValor() * quantidade;
        if (quantidade > 3) {
            return total * 0.95;
        }
        return total;
    }
}
