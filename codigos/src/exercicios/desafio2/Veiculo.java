package exercicios.desafio2;

public class Veiculo {
    private int velocidade = 0;
    private int marcha = 0;
    private boolean ligado = false;

    public void verificarVelocidade() {
        System.out.println("Velocidade atual: " + this.velocidade + " km/h | Marcha atual: " + this.marcha);
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void ligar() {
        if (!this.ligado) {
            this.ligado = true;
            System.out.println("Veículo ligado.");
        } else {
            System.out.println("O veículo já está ligado.");
        }
    }

    public void desligar() {
        if (this.ligado && this.marcha == 0 && this.velocidade == 0) {
            this.ligado = false;
            System.out.println("Veículo desligado com sucesso.");
        } else {
            System.out.println("Não é possível desligar: o veículo precisa estar ligado, em ponto morto (0) e parado (0 km/h).");
        }
    }

    public void acelerar() {
        if (!this.ligado) {
            System.out.println("Ligue o carro antes de acelerar.");
            return;
        }

        if (this.marcha == 0) {
            System.out.println("Ponto morto! Engate a 1ª marcha para acelerar.");
            return;
        }

        int novaVelocidade = this.velocidade + 1;

        if (velocidadePermitidaNaMarcha(this.marcha, novaVelocidade)) {
            this.velocidade = novaVelocidade;
            System.out.println("Acelerando -> Velocidade: " + this.velocidade + " km/h");
        } else {
            System.out.println("Limite máximo da " + this.marcha + "ª marcha atingido (" + this.velocidade + " km/h). Passe para a próxima marcha.");
        }
    }

    public void diminuirVelocidade() {
        if (!this.ligado) {
            System.out.println("Ligue o carro antes de diminuir a velocidade.");
            return;
        }

        if (this.velocidade == 0) {
            System.out.println("O veículo já está parado (0 km/h).");
            return;
        }

        int novaVelocidade = this.velocidade - 1;

        if (velocidadePermitidaNaMarcha(this.marcha, novaVelocidade)) {
            this.velocidade = novaVelocidade;
            System.out.println("Reduzindo -> Velocidade: " + this.velocidade + " km/h");
        } else {
            System.out.println("Limite mínimo da " + this.marcha + "ª marcha atingido (" + this.velocidade + " km/h). Reduza a marcha antes.");
        }
    }

    public void trocarMarcha(int novaMarcha) {
        if (!this.ligado) {
            System.out.println("Ligue o carro antes de trocar de marcha.");
            return;
        }

        if (novaMarcha < 0 || novaMarcha > 6) {
            System.out.println("Marcha inválida! Escolha entre 0 (ponto morto) e 6.");
            return;
        }

        if (Math.abs(novaMarcha - this.marcha) != 1) {
            System.out.println("Não é permitido pular marchas! Marcha atual: " + this.marcha);
            return;
        }

        if (!velocidadeCompativelParaTroca(novaMarcha, this.velocidade)) {
            System.out.println("Velocidade atual (" + this.velocidade + " km/h) incompatível para engatar a " + novaMarcha + "ª marcha.");
            return;
        }

        this.marcha = novaMarcha;
        System.out.println("Marcha alterada para: " + this.marcha);
    }

    public void direcao(String direcao) {
        if (!this.ligado) {
            System.out.println("Ligue o carro antes de mexer na direção!");
            return;
        }

        if (this.velocidade < 1 || this.velocidade > 40) {
            System.out.println("Não é permitido virar a " + this.velocidade + " km/h (permitido apenas entre 1 e 40 km/h).");
            return;
        }

        if ("esquerda".equalsIgnoreCase(direcao)) {
            System.out.println("Virou para a esquerda.");
        } else if ("direita".equalsIgnoreCase(direcao)) {
            System.out.println("Virou para a direita.");
        } else {
            System.out.println("Direção inválida! Escolha 'esquerda' ou 'direita'.");
        }
    }

    // Regra estrita de velocidade durante aceleração/desaceleração
    private boolean velocidadePermitidaNaMarcha(int marcha, int velocidade) {
        return switch (marcha) {
            case 1 -> velocidade >= 0 && velocidade <= 20;
            case 2 -> velocidade >= 21 && velocidade <= 40;
            case 3 -> velocidade >= 41 && velocidade <= 60;
            case 4 -> velocidade >= 61 && velocidade <= 80;
            case 5 -> velocidade >= 81 && velocidade <= 100;
            case 6 -> velocidade >= 101 && velocidade <= 120;
            default -> false;
        };
    }

    // Permite engatar a marcha nos pontos exatos de transição (ex: 20 km/h entre 1ª e 2ª)
    private boolean velocidadeCompativelParaTroca(int marcha, int velocidade) {
        return switch (marcha) {
            case 0 -> velocidade == 0;
            case 1 -> velocidade >= 0 && velocidade <= 21;
            case 2 -> velocidade >= 20 && velocidade <= 41;
            case 3 -> velocidade >= 40 && velocidade <= 61;
            case 4 -> velocidade >= 60 && velocidade <= 81;
            case 5 -> velocidade >= 80 && velocidade <= 101;
            case 6 -> velocidade >= 100 && velocidade <= 120;
            default -> false;
        };
    }
}
