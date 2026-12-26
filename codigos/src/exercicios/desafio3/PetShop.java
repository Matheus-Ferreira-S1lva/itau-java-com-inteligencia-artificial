package exercicios.desafio3;

public class PetShop {
    public static void main(String[] args) {
        MaquinaBanho maquina = new MaquinaBanho();

        System.out.println("=== 1. TESTANDO ERROS INICIAIS ===");
        executar(() -> maquina.darBanho());       // Deve bloquear (sem pet)
        executar(() -> maquina.retirarPet());     // Deve avisar que está vazia

        System.out.println("\n=== 2. TESTANDO CAPACIDADE MÁXIMA ===");
        // Tenta abastecer 16 vezes (32L) para testar a trava nos 30L
        for (int i = 0; i < 16; i++) {
            maquina.abastecerAgua();
        }
        // Tenta abastecer 6 vezes (12L) para testar a trava nos 10L
        for (int i = 0; i < 6; i++) {
            maquina.abastecerShampoo();
        }
        System.out.println("Água atual: " + maquina.getNivelAgua() + "L");
        System.out.println("Shampoo atual: " + maquina.getNivelShampoo() + "L");

        System.out.println("\n=== 3. TESTANDO PET RETIRADO SUJO ===");
        executar(() -> maquina.colocarPet());     // Coloca pet 1
        executar(() -> maquina.colocarPet());     // Deve bloquear (já tem pet)
        executar(() -> maquina.retirarPet());     // Retira sem banho -> Máquina fica suja!
        executar(() -> maquina.colocarPet());     // Deve bloquear (máquina suja)

        System.out.println("\n=== 4. TESTANDO LIMPEZA DA MÁQUINA ===");
        executar(() -> maquina.limparMaquina());  // Consome 3L água e 1L shampoo
        System.out.println("Água pós-limpeza: " + maquina.getNivelAgua() + "L (esperado: 27L)");
        System.out.println("Shampoo pós-limpeza: " + maquina.getNivelShampoo() + "L (esperado: 9L)");

        System.out.println("\n=== 5. TESTANDO BANHO COMPLETO ===");
        executar(() -> maquina.colocarPet());     // Agora deve deixar entrar
        System.out.println("Tem pet na máquina? " + maquina.isTemPet());
        executar(() -> maquina.darBanho());       // Consome 10L água e 2L shampoo
        System.out.println("Pet está limpo? " + maquina.isPetLimpo());
        executar(() -> maquina.retirarPet());     // Sai limpo (máquina continua limpa)

        System.out.println("\n=== RESUMO FINAL ===");
        System.out.println("Água final: " + maquina.getNivelAgua() + "L (esperado: 17L)");
        System.out.println("Shampoo final: " + maquina.getNivelShampoo() + "L (esperado: 7L)");
    }

    // Método auxiliar para capturar suas exceções sem parar o teste
    private static void executar(Runnable acao) {
        try {
            acao.run();
        } catch (IllegalArgumentException e) {
            System.out.println("[BLOQUEADO]: " + e.getMessage());
        }
    }
}