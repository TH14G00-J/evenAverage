import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements will the array have? ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        int sum = 0;
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter a number: ");
            numbers[i] = sc.nextInt();
            if (numbers[i] % 2 == 0) {
                sum += numbers[i];
                count++;
            }
        }

        if (count == 0) {
            System.out.println("NO EVEN NUMBERS");
        }else {
            System.out.printf("AVERAGE OF EVEN NUMBERS = %.1f\n", (double) sum / count);
        }

        sc.close();
    }
}