package exercicios.desafio4;

public class Cinema {
    public static void main(String[] args) {
        Ingresso ingresso = new Ingresso(50.00, "Vingadores");
        Ingresso ingresso2 = new MeiaEntrada(50.00, "Batman");
        Ingresso ingresso3 = new Familia(50.00, "Run", 5);


        ingresso.setDublado("Dublado");
        ingresso2 .setLegendado("Legendado");
        ingresso3.setDublado("Dublado");

        System.out.println("Ingresso normal - Nome: " + ingresso.getNomeFilme() + ", Preço " + ingresso.getValor() + ", " + ingresso.getDublado());
        System.out.println("Ingresso meia entrada - Nome: " + ingresso2.getNomeFilme() + ", Preço " + ingresso2.getValor() + ", " + ingresso2.getLegendado());
        System.out.println("Ingresso familia - Nome: " + ingresso3.getNomeFilme() + ", Preço " + ingresso3.getValor() + ", " + ingresso3.getDublado());
    }
}
