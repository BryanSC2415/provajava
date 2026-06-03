package provinha;

import java.util.ArrayList;
import java.util.Scanner;

public class animeRank {
    public static void animes(ArrayList<String> lista) {
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("Digite nomes de anime para adicionar à lista ou digite 'FIM' para encerrar o programa: ");
            String r = sc.nextLine();
            if (r.equals ("FIM")){
                break;
            }
            lista.add(r);
        }
        System.out.println(lista);
    }
    
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        animes(lista);
    }
}
