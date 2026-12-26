package exercicios.desafio3;

public class MaquinaBanho {
    private int nivelAgua = 0;
    private int nivelShampoo = 0;
    private boolean temPet = false;
    private boolean petLimpo = false;
    private boolean maquinaLimpa = true;

    public boolean isPetLimpo() {
        return petLimpo;
    }

    public boolean isTemPet() {
        return temPet;
    }

    public int getNivelAgua() {
        return nivelAgua;
    }

    public int getNivelShampoo() {
        return nivelShampoo;
    }

    public void abastecerAgua() {
        if (nivelAgua + 2 > 30) {
            System.out.println("Limite máximo (30L) de abastecimento de água atingido.");
        } else {
            nivelAgua += 2;
        }
    }

    public void abastecerShampoo() {
        if (nivelShampoo + 2 > 10) {
            System.out.println("Limite máximo (10L) de abastecimento de shampoo atingido.");
        } else {
            nivelShampoo += 2;
        }
    }

    public void colocarPet() {
        if (temPet) {
            throw new IllegalArgumentException("Já há um pet dentro da máquina, operação bloqueada.");
        }

        if (!maquinaLimpa) {
            throw new IllegalArgumentException("A máquina está suja e precisa ser limpa antes de usar.");
        }

        temPet = true;
        petLimpo = false;
        System.out.println("Pet colocado na máquina.");
    }

    public void retirarPet() {
        if (!temPet) {
            System.out.println("Não há nenhum pet dentro da máquina.");
            return;
        }

        temPet = false;
        if (!petLimpo) {
            maquinaLimpa = false;
            System.out.println("Pet foi retirado sem ter tomado banho. A máquina ficou suja.");
        } else {
            System.out.println("Pet limpo retirado da máquina com sucesso.");
        }
    }

    public void darBanho() {
        if (!temPet) {
            throw new IllegalArgumentException("Não há pet dentro da máquina para dar banho.");
        }

        if (nivelAgua >= 10 && nivelShampoo >= 2) {
            nivelAgua -= 10;
            nivelShampoo -= 2;
            petLimpo = true;
            System.out.println("Banho concluído! O pet está limpo.");
        } else {
            throw new IllegalArgumentException("Banho bloqueado: verifique se há pelo menos 10L de água e 2L de shampoo.");
        }
    }

    public void limparMaquina() {
        if (temPet) {
            throw new IllegalArgumentException("Há um pet dentro da máquina, retire-o antes de limpar.");
        }

        if (nivelAgua >= 3 && nivelShampoo >= 1) {
            nivelAgua -= 3;
            nivelShampoo -= 1;
            maquinaLimpa = true;
            System.out.println("Máquina limpa com sucesso.");
        } else {
            throw new IllegalArgumentException("Limpeza bloqueada: são necessários pelo menos 3L de água e 1L de shampoo.");
        }
    }
}
