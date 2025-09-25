import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tab = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                tab[i][j] = ' ';

        char jogador = 'X';
        int jogadas = 0;
        boolean ganhou = false;

        while (jogadas < 9 && !ganhou) {
            imprimirTabuleiro(tab);
            System.out.println("Jogador " + jogador + ", escolha linha (1-3) e coluna (1-3):");
            int linha = sc.nextInt() - 1;
            int coluna = sc.nextInt() - 1;

            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                System.out.println("Posição inválida. Tente novamente.");
                continue;
            }
            if (tab[linha][coluna] != ' ') {
                System.out.println("Posição já ocupada. Tente outra.");
                continue;
            }

            tab[linha][coluna] = jogador;
            jogadas++;

            if (verificarVencedor(tab, jogador)) {
                imprimirTabuleiro(tab);
                System.out.println("Jogador " + jogador + " venceu!");
                ganhou = true;
                break;
            }

            jogador = (jogador == 'X') ? 'O' : 'X';
        }

        if (!ganhou) {
            imprimirTabuleiro(tab);
            System.out.println("Empate!");
        }

        sc.close();
    }

    private static void imprimirTabuleiro(char[][] t) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(t[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    private static boolean verificarVencedor(char[][] t, char p) {
        // linhas e colunas
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == p && t[i][1] == p && t[i][2] == p) return true;
            if (t[0][i] == p && t[1][i] == p && t[2][i] == p) return true;
        }
        // diagonais
        if (t[0][0] == p && t[1][1] == p && t[2][2] == p) return true;
        if (t[0][2] == p && t[1][1] == p && t[2][0] == p) return true;
        return false;
    }
}
