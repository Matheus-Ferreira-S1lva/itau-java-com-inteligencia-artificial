package exercicios.desafio1;

public class CaixaEletronico {
    public static void main(String[] args) {
        System.out.println("=== TESTE 1: CONTA ACIMA DE R$ 500 (Limite 50%) ===");
        ContaBancaria conta1 = new ContaBancaria(600.0); // Limite deve ser R$ 300.0
        System.out.println("Saldo inicial: R$ " + conta1.getSaldo());
        conta1.consultarChequeEspecial();
        System.out.println("Está usando cheque especial? " + conta1.estarUsandoChequeEspecial());

        System.out.println("\n=== TESTE 2: ENTRANDO NO CHEQUE ESPECIAL (SAQUE + BOLETO) ===");
        conta1.sacar(700.0); // Usa R$ 100 do cheque especial -> Taxa anotada: R$ 20.0
        conta1.pagarBoleto(50.0); // Usa mais R$ 50 do cheque especial -> Taxa acumulada: R$ 30.0 (20 + 10)
        System.out.println("Saldo atual: R$ " + conta1.getSaldo()); // Deve ser -150.0
        System.out.println("Está usando cheque especial? " + conta1.estarUsandoChequeEspecial()); // Deve ser true
        conta1.consultarChequeEspecial(); // Total: 300 | Usado: 150 | Disponível: 150

        System.out.println("\n=== TESTE 3: DEPÓSITO MENOR QUE A TAXA (DEPÓSITO PICADO) ===");
        // A taxa acumulada é R$ 30.0. Vamos depositar apenas R$ 10.0.
        conta1.depositar(10.0);
        System.out.println("Saldo após depositar R$ 10 (abateu só taxa): R$ " + conta1.getSaldo()); // Deve continuar -150.0

        System.out.println("\n=== TESTE 4: QUITAÇÃO DA TAXA E DO CHEQUE ESPECIAL ===");
        // Ainda faltam R$ 20.0 de taxa + R$ 150.0 de saldo negativo = R$ 170.0 para zerar tudo.
        // Vamos depositar R$ 200.0 -> Deve sobrar R$ 30.0 positivos!
        conta1.depositar(200.0);
        System.out.println("Saldo final após depositar R$ 200: R$ " + conta1.getSaldo()); // Deve ser 30.0
        System.out.println("Está usando cheque especial? " + conta1.estarUsandoChequeEspecial()); // Deve ser false
        conta1.consultarChequeEspecial(); // Total: 300 | Usado: 0 | Disponível: 300

        System.out.println("\n=== TESTE 5: CONTA ATÉ R$ 500 (Limite fixo R$ 50) ===");
        ContaBancaria conta2 = new ContaBancaria(400.0); // Limite deve ser R$ 50.0
        conta2.consultarChequeEspecial();

        System.out.println("\n=== TESTE 6: TENTATIVA DE SAQUE ACIMA DO LIMITE ===");
        try {
            conta2.sacar(460.0); // Máximo permitido é 400 + 50 = 450
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueado com sucesso: " + e.getMessage());
        }
    }
}
