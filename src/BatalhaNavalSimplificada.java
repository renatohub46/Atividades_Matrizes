import java.util.Random;
import java.util.Scanner;

public class BatalhaNavalSimplificada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int linhas = 7, colunas = 7;
        boolean[][] navios = new boolean[linhas][colunas];
        char[][] mapa = new char[linhas][colunas];

        // inicializa mapa com '.'
        for (int i = 0; i < linhas; i++)
            for (int j = 0; j < colunas; j++)
                mapa[i][j] = '.';

        // sorteia 3 navios sem duplicar
        int naviosColocados = 0;
        while (naviosColocados < 3) {
            int r = rand.nextInt(linhas);
            int c = rand.nextInt(colunas);
            if (!navios[r][c]) {
                navios[r][c] = true;
                naviosColocados++;
            }
        }

        System.out.println("Batalha Naval 7x7 - encontre os 3 navios!");
        int acertos = 0;
        int tentativas = 0;

        while (acertos < 3) {
            imprimirMapa(mapa);
            System.out.print("Digite linha (1-7): ");
            int r = sc.nextInt() - 1;
            System.out.print("Digite coluna (1-7): ");
            int c = sc.nextInt() - 1;

            if (r < 0 || r >= 7 || c < 0 || c >= 7) {
                System.out.println("Posição inválida. Tente novamente.");
                continue;
            }
            if (mapa[r][c] != '.') {
                System.out.println("Você já tentou essa posição. Escolha outra.");
                continue;
            }

            tentativas++;
            if (navios[r][c]) {
                System.out.println("ACERTOU!");
                mapa[r][c] = 'X';
                acertos++;
            } else {
                System.out.println("ÁGUA.");
                mapa[r][c] = 'O';
            }
        }

        System.out.println("Parabéns! Você afundou todos os navios em " + tentativas + " tentativas.");
        // mostrar onde estavam os navios (opcional)
        System.out.println("Mapa final (X = navio encontrado, O = água, N = navio escondido se não encontrado):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (mapa[i][j] == 'X' || mapa[i][j] == 'O') {
                    System.out.print(mapa[i][j] + " ");
                } else {
                    // se não foi tentada, mostra se tinha navio
                    System.out.print((navios[i][j] ? 'N' : '.') + " ");
                }
            }
            System.out.println();
        }

        sc.close();
    }

    private static void imprimirMapa(char[][] m) {
        System.out.println("Mapa:");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}
