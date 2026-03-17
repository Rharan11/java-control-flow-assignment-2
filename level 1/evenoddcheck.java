import java.util.Scanner;

// Program to check if a number is even or odd
class EvenOddCheck {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variable declaration
        int number;

        // Taking user input
        System.out.print("Enter a number: ");
        number = input.nextInt();

        // Boolean expression
        boolean isEven = (number % 2 == 0);

        // Conditional statement
        if (isEven) {
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is Odd");
        }

        input.close();
    }
}