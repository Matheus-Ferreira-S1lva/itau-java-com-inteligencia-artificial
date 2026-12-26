package exercicios.desafio5;

public class loja {
    public static void main(String[] args) {

        // Criando o gerente
        Gerente gerente = new Gerente(
                "Carlos", "carlos@email.com", "123"
        );

        // Criando vendedores
        Vendedor vendedor1 = new Vendedor(
                "João", "joao@email.com", "123"
        );

        Vendedor vendedor2 = new Vendedor(
                "Maria", "maria@email.com", "456"
        );

        // Criando atendentes
        Atendente atendente1 = new Atendente(
                "Pedro", "pedro@email.com", "789"
        );

        Atendente atendente2 = new Atendente(
                "Ana", "ana@email.com", "321"
        );

        // Registrando vendas
        vendedor1.realizarVendas();
        vendedor1.realizarVendas();
        vendedor1.realizarVendas();

        vendedor2.realizarVendas();
        vendedor2.realizarVendas();

        // Registrando pagamentos
        atendente1.receberPagamentos(150.0);
        atendente1.receberPagamentos(250.0);

        atendente2.receberPagamentos(300.0);
        atendente2.receberPagamentos(100.0);

        // Adicionando funcionários ao gerente
        gerente.addFuncionario(vendedor1);
        gerente.addFuncionario(vendedor2);
        gerente.addFuncionario(atendente1);
        gerente.addFuncionario(atendente2);

        // Gerando relatório financeiro
        gerente.gerarRelatorioFinanceiro();
    }
}
