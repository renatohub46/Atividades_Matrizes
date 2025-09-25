import java.util.Scanner;

public class SomaLinhasColunas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];

        System.out.println("Digite os 9 valores da matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + (i+1) + "," + (j+1) + "]: ");
                mat[i][j] = sc.nextInt();
            }
        }

        // Soma das linhas
        for (int i = 0; i < 3; i++) {
            int somaLinha = 0;
            for (int j = 0; j < 3; j++) somaLinha += mat[i][j];
            System.out.println("Soma da linha " + (i+1) + " = " + somaLinha);
        }

        // Soma das colunas
        for (int j = 0; j < 3; j++) {
            int somaColuna = 0;
            for (int i = 0; i < 3; i++) somaColuna += mat[i][j];
            System.out.println("Soma da coluna " + (j+1) + " = " + somaColuna);
        }

        sc.close();
    }
}
