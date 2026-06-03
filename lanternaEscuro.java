package provinha;

import java.util.Scanner;

public class lanternaEscuro {

    public static void main(String[] args) {
        int bateria = 100;
        Scanner sc = new Scanner(System.in);
        System.out.println("========== Corredor Escuro ==========");
        while (bateria > 0) {
            System.out.println("1- Caminhar.");
            System.out.println("2- Trocar pilhas.");
            int escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    System.out.println("Você caminha lentamente sentindo algo à espreita.");
                    bateria -= 20;
                    if (bateria < 0) {
                        bateria = 0;
                    }
                    System.out.println("Bateria atual da lanterna: " + bateria + "%");
                    break;
                case 2:
                    System.out.println("Você recarregou um pouco a bateria.");
                    bateria += 40;
                    if (bateria > 100) {
                        bateria = 100;
                    }
                    System.out.println("Bateria atual da lanterna: " + bateria + "%");
                    break;
                default:
                    System.out.println("Você se assusta e derruba a lanterna, -5% de bateria. ");
                    bateria -= 5;
                    System.out.println("Bateria atual da lanterna: " + bateria + "%");
            }
        }
        System.out.println("Game over.");

    }
}
