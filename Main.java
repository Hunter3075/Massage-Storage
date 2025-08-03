import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main (String [] args) {
        Scanner numberInput = new Scanner(System.in);
        Scanner playerInput = new Scanner(System.in);
        int num1;
        int num2;
        int num3;
        String message1;

        num1 = 1;
        num2 = 1;
        num3 = 1;
        message1 = "Nothing was set up yet";

        for (int b = 0; b < 2;) {
            try {
                // set the password
                System.out.println("Hello user, choose your 3 number password, press enter after each number");
                num1 = numberInput.nextInt();
                num2 = numberInput.nextInt();
                num3 = numberInput.nextInt();
                // set a massage you want to store
                System.out.println("Write a message that you want to store.");
                message1 = playerInput.nextLine();
                b = 2;
            } catch (InputMismatchException e) {
                numberInput.nextLine();
            }
        }
        // "Clean" the text
        for (int i = 0; i < 1000; ++i) {
            System.out.println("");
        }

        //check if it is correct
        while (true) {
            try {
                System.out.println("Enter the password");
                // setting up guess password
                int gnum1 = numberInput.nextInt();
                int gnum2 = numberInput.nextInt();
                int gnum3 = numberInput.nextInt();
                if (gnum1 == num1 && gnum2 == num2 && gnum3 == num3) {
                    System.out.println("You entered the correct password. Here is the message:" + "\n" + message1);
                } else {
                    System.out.println("You entered an incorrect password, try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                numberInput.nextLine();
            }
        }

    }
}
