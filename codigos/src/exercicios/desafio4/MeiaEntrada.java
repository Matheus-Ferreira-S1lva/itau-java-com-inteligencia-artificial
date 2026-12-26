package exercicios.desafio4;

public class MeiaEntrada extends Ingresso {
    public MeiaEntrada(double valor, String nomeFilme) {
        super(valor, nomeFilme);
    }

    @Override
    public double getValor() {
        return super.getValor() * 0.5;
    }
}

