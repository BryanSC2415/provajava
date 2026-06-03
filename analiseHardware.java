package provinha;

import java.util.Scanner;

public class analiseHardware {

    public static void sla(int gpu, int cpu) {
        if (gpu > cpu) {
            if (gpu - cpu > 15) {
                System.out.println("Sua CPU é muito fraca.");
            } else if (gpu - cpu <= 15) {
                System.out.println("Sem problema de gargalo.");
            }
        }
        if (cpu > gpu) {
            if (cpu - gpu > 15) {
                System.out.println("Sua GPU é muito fraca.");
            } else if (cpu - gpu <= 15) {
                System.out.println("Sem problema de gargalo.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========== Dá gargalo? ==========");
        System.out.println("Digite o número de potência da sua GPU: ");
        int gpu = sc.nextInt();
        System.out.println("Agora, digite o número de potência da sua CPU: ");
        int cpu = sc.nextInt();
        sla(gpu, cpu);
    }
}
