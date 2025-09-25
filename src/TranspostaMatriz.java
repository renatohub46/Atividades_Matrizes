import java.util.Random;

public class TranspostaMatriz {
    public static void main(String[] args) {
        Random rand = new Random();
        int[][] mat = new int[3][2];

        System.out.println("Matriz original 3x2:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                mat[i][j] = rand.nextInt(10) + 1;
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }

        int[][] transposta = new int[2][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                transposta[j][i] = mat[i][j];
            }
        }

        System.out.println("\nMatriz transposta 2x3:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(transposta[i][j] + " ");
            }
            System.out.println();
        }
    }
}
