import java.util.Random;

public class DiagonalPrincipal {
    public static void main(String[] args) {
        Random rand = new Random();
        int[][] mat = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                mat[i][j] = rand.nextInt(50) + 1; // 1-50
            }
        }

        System.out.println("Matriz 4x4:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.printf("%3d ", mat[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nElementos da diagonal principal:");
        for (int i = 0; i < 4; i++) {
            System.out.println("mat[" + i + "][" + i + "] = " + mat[i][i]);
        }
    }
}
