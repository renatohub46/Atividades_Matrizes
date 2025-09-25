import java.util.Scanner;

public class RankingDeNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] alunos = new String[5];
        double[][] notas = new double[5][2];

        for (int i = 0; i < 5; i++) {
            System.out.print("Nome do aluno " + (i+1) + ": ");
            alunos[i] = sc.next();
            System.out.print("Nota 1: ");
            notas[i][0] = sc.nextDouble();
            System.out.print("Nota 2: ");
            notas[i][1] = sc.nextDouble();
        }

        System.out.println("\nMédias:");
        for (int i = 0; i < 5; i++) {
            double media = (notas[i][0] + notas[i][1]) / 2.0;
            System.out.printf("%s -> Média: %.2f%n", alunos[i], media);
        }

        sc.close();
    }
}
