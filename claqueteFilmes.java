package provinha;

import java.util.Arrays;
import java.util.Scanner;

public class claqueteFilmes {
    public static void main(String[] args) {
        String[][] matriz = new String [3][3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(j == 0){
                System.out.println("Digite o título do filme: ");
                matriz[i][j] = sc.nextLine();
                System.out.printf("%4d", matriz[i][j]);
                } else if (j == 1){
                    System.out.println("Digite o gênero do filme: ");
                    matriz[i][j] = sc.nextLine();
                    System.out.printf("%4d", matriz[i][j]);
                } else if (j == 2){
                    System.out.println("Digite a nota do filme: ");
                    matriz [i][j] = sc.nextLine();
                    System.out.printf("%4d", matriz[i][j]);
                } 
            }
           
        }
    }
}
