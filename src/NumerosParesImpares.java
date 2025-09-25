import java.util.Random;

public class NumerosParesImpares {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = new int[15];

        System.out.println("Vetor com 15 números aleatórios (1-100):");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100) + 1;
            System.out.print(arr[i] + (i < arr.length-1 ? ", " : "\n"));
        }

        System.out.print("Pares: ");
        for (int n : arr) {
            if (n % 2 == 0) System.out.print(n + " ");
        }
        System.out.println();

        System.out.print("Ímpares: ");
        for (int n : arr) {
            if (n % 2 != 0) System.out.print(n + " ");
        }
        System.out.println();
    }
}
