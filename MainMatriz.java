package view;

import java.util.Random;

public class MainMatriz {

    public static void main(String[] args) {
        Random random = new Random();
        int[][] matriz = new int[3][5];

        
        System.out.println("Matriz gerada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = random.nextInt(100) + 1;
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        
        for (int i = 0; i < 3; i++) {
            Thread_SomaLinha thread = new Thread_SomaLinha(matriz[i], i + 1);
            thread.start();
        }
    }
}
