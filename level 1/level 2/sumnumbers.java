import java.util.Scanner;

// Program to find sum of numbers from 1 to n
class SumNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n;
        int sum = 0;
        int i = 1;

        System.out.print("Enter a number: ");
        n = input.nextInt();

        while (i <= n) {
            sum = sum + i;
            i++;
        }

        System.out.println("Sum = " + sum);

        input.close();
    }
}