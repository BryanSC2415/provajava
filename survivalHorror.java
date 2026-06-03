package provinha;

import java.util.Scanner;

public class survivalHorror {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int progresso = 0;
        boolean fuga = false;
        do {
            System.out.println("========== FUJA ==========");
            System.out.println("1- Reparar gerador");
            System.out.println("2- Esconder-se");
            System.out.println("0- Correr para a floresta (desistência)");
            int escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("Você reparou um pouco o gerador.");
                    progresso += 25;
                    System.out.println("Progresso atual: " + progresso + "%");
                    if (progresso == 100) {
                        fuga = true;
                    }
                    escolha = 5;
                    break;
                case 2:
                    System.out.println("Você se esconde em um armário e espera os passos se afastarem.");
                    break;
                case 0:
                    System.out.println("Você corre sem rumo em direção à floresta escura.");
                    fuga = true;
                    break;
            }
        } while (fuga != true);
        if (progresso == 100) {
            System.out.println("Você completou o reparo e fugiu do assassino.");
        } else {
            System.out.println("Game over.");
        }
    }
}
