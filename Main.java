import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long[][] rounds = new long[n][n];
        for (int i = 0; i < n; i++) {
            rounds[0][i] = scanner.nextLong();
        }
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                rounds[i][j] = scanner.nextLong();
            }
        }

        long[][] result = distribute(n, rounds);

        for (long x : result[0]) System.out.print(x + " ");
        System.out.println();
        for (long x : result[1]) System.out.print(x + " ");
    }

    public static long[][] distribute(int n, long[][] rounds) {
        ArrayList<Long> vasylNumbers = new ArrayList<>();
        ArrayList<Long> petroNumbers = new ArrayList<>();

        long previousSum = 0;
        for (int i = 0; i < n; i++) {
            previousSum += rounds[0][i];
        }

        for (int i = 0; i < n - 1; i++) {
            long currentSum = 0;
            for (int j = 0; j < n - 1 - i; j++) {
                currentSum += rounds[i + 1][j];
            }
            long hiddenNumber = previousSum - currentSum;

            if (i % 2 == 0) vasylNumbers.add(hiddenNumber);
            else petroNumbers.add(hiddenNumber);

            previousSum = currentSum;
        }

        if ((n - 1) % 2 == 0) vasylNumbers.add(previousSum);
        else petroNumbers.add(previousSum);

        Collections.sort(vasylNumbers);
        Collections.sort(petroNumbers);

        return new long[][] {
                vasylNumbers.stream().mapToLong(l -> l).toArray(),
                petroNumbers.stream().mapToLong(l -> l).toArray()
        };
    }
}