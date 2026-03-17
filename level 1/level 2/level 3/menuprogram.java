import java.util.Scanner;

// Program demonstrating switch statement
class MenuProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");

        System.out.print("Enter your choice: ");
        choice = input.nextInt();

        int num1 = 10;
        int num2 = 5;

        switch (choice) {

            case 1:
                System.out.println("Addition: " + (num1 + num2));
                break;

            case 2:
                System.out.println("Subtraction: " + (num1 - num2));
                break;

            case 3:
                System.out.println("Multiplication: " + (num1 * num2));
                break;

            default:
                System.out.println("Invalid choice");
        }

        input.close();
    }
}