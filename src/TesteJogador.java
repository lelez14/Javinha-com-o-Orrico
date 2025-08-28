//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TesteJogador {
    public static void main(String[] args) {
        System.out.println("-----Simulando partida-----");
        Jogador heroi = new Jogador("goku");

        System.out.println("\nDerrotando um inimigo...");
        heroi.adicionarPontos(50);

        System.out.println("\nRecebendo um ataque forte...");
        heroi.receberDano(40);

        System.out.println("\nUsando uma poção...");
        heroi. receberCura(25);

        System.out.println("\nUsandando outra poção forte...");
        heroi.receberCura(30);

        System.out.println("\nRecebendo ataque devastador...");
        heroi.receberDano(150);

    }
}