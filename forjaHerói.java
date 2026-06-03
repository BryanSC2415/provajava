package provinha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class forjaHerói {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> corpo = new ArrayList<>();
        ArrayList<String> bau = new ArrayList<>();
        corpo.add("Capacete");
        corpo.add("Peitoral");
        bau.add("espada");
        bau.add("escudo");
        bau.add("calças");
        int escolha;
        System.out.println("========== RPG ==========");

        do {
            System.out.println("1- Checar inventário");
            System.out.println("2- Checar baú");
            System.out.println("3- Sair");
            escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("Você tem " + (4 - corpo.size()) + " espaços disponíveis.");
                    System.out.println(corpo);
                    break;
                case 2:
                    System.out.println("===== Baú =====");
                    System.out.println("Itens no báu: " + bau);
                    System.out.println("Digite o nome do item que deseja pegar: ");
                    sc.nextLine();
                    String pegar = sc.nextLine().toLowerCase();
                    if (bau.contains(pegar)) {
                        if (corpo.size() >= 4){
                            System.out.println("Inventário lotado.");
                            break;
                        }
                        corpo.add(pegar);
                        bau.remove(pegar);
                        System.out.println("Pegou " + pegar + "!");
                    } else {
                        System.out.println("Este item não está no baú.");
                        break;
                    }
                    break;
            }
        } while (escolha != 3);
        System.out.println("Valeu!");
    }
}
