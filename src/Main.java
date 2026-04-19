import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        ArrayList<Long> vasylNumbers = new ArrayList<>();
        ArrayList<Long> petroNumbers = new ArrayList<>();

        long previousSum = 0;
        for (int i = 0; i < n; i++) {
            previousSum = previousSum + scanner.nextLong();
        }

        for (int i = 0; i < n - 1; i++) {
            long currentSum = 0;
            int totalNumbers = n - 1 - i;

            for (int j = 0; j < totalNumbers; j++) {
                currentSum = currentSum + scanner.nextLong();
            }

            long hiddenNumber = previousSum - currentSum;

            if (i % 2 == 0) {
                vasylNumbers.add(hiddenNumber);
            } else {
                petroNumbers.add(hiddenNumber);
            }

            previousSum = currentSum;
        }


        if ((n - 1) % 2 == 0) {
            vasylNumbers.add(previousSum);
        } else {
            petroNumbers.add(previousSum);
        }

        Collections.sort(vasylNumbers);
        Collections.sort(petroNumbers);


        for (int j = 0; j < vasylNumbers.size(); j++) {
            System.out.print(vasylNumbers.get(j) + " ");
        }
        System.out.println();

        for (int j = 0; j < petroNumbers.size(); j++) {
            System.out.print(petroNumbers.get(j) + " ");
        }
    }
}