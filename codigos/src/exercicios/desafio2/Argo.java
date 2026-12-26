package exercicios.desafio2;

public class Argo {
    public static void main(String[] args) {
        Veiculo argo = new Veiculo();

        System.out.println("=== 1. TESTES COM O CARRO DESLIGADO ===");
        argo.acelerar();
        argo.trocarMarcha(1);
        argo.direcao("esquerda");

        System.out.println("\n=== 2. LIGANDO E TESTANDO PONTO MORTO ===");
        argo.ligar();
        argo.acelerar(); // Deve avisar que está em ponto morto
        argo.trocarMarcha(2); // Deve bloquear por pular marcha

        System.out.println("\n=== 3. SUBINDO MARCHAS ATÉ 120 KM/H (VELOCIDADE MÁXIMA) ===");
        for (int marcha = 1; marcha <= 6; marcha++) {
            argo.trocarMarcha(marcha);
            for (int i = 0; i < 20; i++) {
                argo.acelerar();
            }
        }
        argo.verificarVelocidade();
        argo.acelerar(); // Deve bloquear no limite máximo de 120 km/h

        System.out.println("\n=== 4. TESTANDO DIREÇÃO ACIMA DE 40 KM/H ===");
        argo.direcao("direita"); // Deve bloquear pois está a 120 km/h

        System.out.println("\n=== 5. TENTANDO DESLIGAR EM MOVIMENTO ===");
        argo.desligar(); // Deve bloquear

        System.out.println("\n=== 6. REDUZINDO ATÉ PARAR E VIRANDO NA FAIXA PERMITIDA ===");
        for (int marcha = 6; marcha >= 1; marcha--) {
            if (marcha < 6) {
                argo.trocarMarcha(marcha);
            }
            for (int i = 0; i < 20; i++) {
                argo.diminuirVelocidade();
                // Testa virar assim que entrar na faixa permitida (ex: 30 km/h)
                if (argo.getVelocidade() == 30) {
                    argo.direcao("esquerda");
                }
            }
        }

        System.out.println("\n=== 7. PONTO MORTO E DESLIGAMENTO FINAL ===");
        argo.diminuirVelocidade(); // Reduz o último 1 km/h para chegar a 0 km/h
        argo.verificarVelocidade(); // Agora mostrará 0 km/h | Marcha 1
        argo.direcao("direita"); // Agora vai bloquear pois está parado (0 km/h)
        argo.trocarMarcha(0); // Engata ponto morto com sucesso
        argo.desligar(); // Desliga o veículo com sucesso
    }
}
