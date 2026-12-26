package exercicios.desafio5;

public class Atendente extends Usuario {
    private Double valorEmCaixa = 0.0;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public void receberPagamentos(Double valorRecebido) {
        if (valorRecebido != null && valorRecebido > 0) {
            valorEmCaixa += valorRecebido;
        }
    }

    public Double getValorEmCaixa() {
        return valorEmCaixa;
    }

    public void fecharCaixa() {
        valorEmCaixa = 0.0;
    }
}
