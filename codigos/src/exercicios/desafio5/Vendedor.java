package exercicios.desafio5;

public class Vendedor extends Usuario {
    private int vendas = 0;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public int getVendas() {
        return vendas;
    }

    public String realizarVendas() {
        return "Venda realizada, total de vendas: " + ++vendas;
    }
}
