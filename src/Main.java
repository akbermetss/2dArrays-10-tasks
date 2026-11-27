import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // TASK 1
        System.out.println("<<<< TASK 1 >>>>");
        int[] arr1 = {8, 67, -9, 1, 0, 2, 98, 17};

        for (int i = 0; i < arr1.length; i += 2) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();

        // TASK 2
        System.out.println("<<<< TASK 2 >>>>");

        int[] arr2 = {3, -2, 0, 7, -4, 5, 1, -8, 2, 0};
        int sum = 0;

        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] > 0) {
                sum = sum + arr2[i];
            }
        }

        System.out.println("Sum of positive numbers: " + sum);

        // TASK 3
        System.out.println("<<<< TASK 3 >>>>");

        Scanner scanner = new Scanner(System.in);
        int[] arr3 = new int[8];

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < arr3.length; i++) {
            arr3[i] = scanner.nextInt();
        }

        int count = 0;
        for (int i = 0; i < arr3.length; i++) {
            if (arr3[i] >= 10 && arr3[i] <= 20) {
                count++;
            }
        }

        System.out.println("Count of numbers from 10 to 20: " + count);

        // TASK 4
        System.out.println("<<<< TASK 4 >>>>");

        int[] arr4 = new int[7];

        System.out.println("Enter 7 integers:");
        for (int i = 0; i < arr4.length; i++) {
            arr4[i] = scanner.nextInt();
        }

        int min = arr4[0];
        int minIndex = 0;

        for (int i = 1; i < arr4.length; i++) {
            if (arr4[i] < min) {
                min = arr4[i];
                minIndex = i;
            }
        }

        System.out.println("Min: " + min + ", index: " + minIndex);

        // TASK 5
        System.out.println("<<<< TASK 5 >>>>");

        int[] arr5 = new int[6];

        System.out.println("Enter 6 integers:");
        for (int i = 0; i < arr5.length; i++) {
            arr5[i] = scanner.nextInt();
        }

        for (int i = 0; i < arr5.length; i++) {
            arr5[i] = arr5[i] + 5;
        }

        for (int i = 0; i < arr5.length; i++) {
            System.out.print(arr5[i] + " ");
        }
        System.out.println();
        System.out.println();

        // TASK 6

        System.out.println("<<<< TASK 6 >>>>");

        int[] arr6 = new int[8];

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < arr6.length; i++) {
            arr6[i] = scanner.nextInt();
        }

        int first = arr6[0];
        int countOfGreater = 0;

        for (int i = 1; i < arr6.length; i++) {
            if (arr6[i] > first) {
                countOfGreater++;
            }
        }

        System.out.println("Count: " + countOfGreater);
        System.out.println();

        // TASK 7
        System.out.println("<<<< TASK 7 >>>>");
        int[] arr7 = new int[8];
        int[] evenNumbers = new int[8];
        int evenCount = 0;

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < arr7.length; i++) {
            arr7[i] = scanner.nextInt();
        }

        for (int i = 0; i < arr7.length; i++) {
            if (arr7[i] % 2 == 0) {
                evenNumbers[evenCount] = arr7[i];
                evenCount++;
            }
        }

        for (int i = 0; i < evenCount; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();
        System.out.println();

        // TASK 8
        System.out.println("<<<< TASK 8 >>>>");
        double[] temps = new double[7];

        System.out.println("Enter 7 daily temperatures:");
        double sumOfArr8 = 0;
        for (int i = 0; i < temps.length; i++) {
            temps[i] = scanner.nextDouble();
            sumOfArr8 += temps[i];
        }

        double average = sumOfArr8 / temps.length;

        int aboveCount = 0;
        for (int i = 0; i < temps.length; i++) {
            if (temps[i] > average) {
                aboveCount++;
            }
        }

        System.out.println("Average: " + average + "; above: " + aboveCount);
        System.out.println();

        // TASK 9
        System.out.println("<<<< TASK 9 >>>>");
        int[][] timetable = {
                {1, 45, 33},
                {89, 14, 8}
        };

        for (int row = 0; row < timetable.length; row++) {
            for (int col = 0; col < timetable[row].length; col++) {
                System.out.print(timetable[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();

        // TASK 10
        System.out.println("<<<< TASK 10 >>>>");
        int[][] matrix = {
                {9, 0, 35},
                {0, 65, 6},
                {1, 8, 0}
        };

        int zeroCount = 0;

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 0) {
                    zeroCount++;
                }
            }
        }

        System.out.println("Zeros: " + zeroCount);
        scanner.close();


    }
}