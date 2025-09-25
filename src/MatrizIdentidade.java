public class MatrizIdentidade {
    public static void main(String[] args) {
        int[][] mat = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                mat[i][j] = (i == j) ? 1 : 0;
            }
        }

        System.out.println("Matriz Identidade 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
