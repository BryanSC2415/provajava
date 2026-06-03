package provinha;

import java.util.HashSet;
import java.util.Scanner;

public class hallGames {

    public static void main(String[] args) {
        HashSet<String> jogos = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        int escolha;
        do {
            System.out.println("========== MENU ==========");
            System.out.println("1- Indicar um jogo.");
            System.out.println("2- Ver Lista.");
            System.out.println("0- Sair.");
            escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("Digite um jogo como indicação: ");
                    sc.nextLine();
                    String jogo = sc.nextLine();
                    if (jogos.contains(jogo)) {
                        System.out.println("Esse jogo já foi inserido!");
                    } else {
                        jogos.add(jogo);
                        System.out.println("Jogo adicionado!");
                    }
                    break;
                case 2:
                    System.out.println(jogos);
                    break;
            }
        } while (escolha != 0);
        System.out.println("VALEU!");
    }
}
