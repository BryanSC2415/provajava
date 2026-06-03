package provinha;

import java.util.HashSet;
import java.util.Scanner;

public class catracaVip {
static HashSet<String> cpf = new HashSet<>();
    public static boolean existe(HashSet<String> cpf, String num) {
        boolean e = false;
        if (cpf.contains(num)) {
            e = true;
        } 
        return e;
    }
    public static void cpfs(HashSet<String> cpf) {
        cpf.add("1234");
        cpf.add("4321");
        cpf.add("0000");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        cpfs(cpf);
        System.out.println("Digite a senha de 4 digitos para verificar se é VIP: ");
        String num = sc.nextLine();
        existe(cpf, num);
        if (existe(cpf,num)){
            System.out.println("VIP detectado, bem vindo!");
        } else {
            System.out.println("Acesso negado.");
        }
    }
}
