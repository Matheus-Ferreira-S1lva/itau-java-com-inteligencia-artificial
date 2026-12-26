package exercicios.desafio5;

import java.util.ArrayList;
import java.util.List;

public class Gerente extends Usuario {
    private List<Usuario> funcionarios = new ArrayList<>();

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public void addFuncionario(Usuario funcionario) {
        funcionarios.add(funcionario);
    }

    public void gerarRelatorioFinanceiro() {
        consultarVendas();
        valorEmCaixa();
    }

    public void consultarVendas() {
        int vendas = 0;
        for (Usuario funcionario : funcionarios) {
            if (funcionario instanceof Vendedor) {
                Vendedor vendedor = (Vendedor) funcionario;
                vendas += vendedor.getVendas();
            }
        }
        System.out.println("Total de vendas: " + vendas);
    }

    public void valorEmCaixa() {
        double valorCaixa = 0.0;
        for  (Usuario funcionario : funcionarios) {
            if (funcionario instanceof Atendente) {
                Atendente atendente = (Atendente) funcionario;
                valorCaixa += atendente.getValorEmCaixa();
            }
        }
        System.out.println("Valor em caixa: " + valorCaixa);
    }
}
