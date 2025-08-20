import java.util.Random;
import java.util.Scanner;

public class Guessing_Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int computer_Num = random.nextInt(1, 101);
        boolean On = true;

        while(On) {
            System.out.print("Choose a # from 1 to 100: ");
            int user_Num = scanner.nextInt();
            if (user_Num > 100) {
                System.out.println("Your number choice is above the limit");

            } else if (user_Num < 1) {
                System.out.println("Your number choice is below the limit");

            } else if (user_Num > computer_Num) {
                System.out.println("To High!");

            } else if (user_Num < computer_Num) {
                System.out.println("Too Low!");

            } else {
                System.out.println("You got it! Good Job!");
                On = false;
            }
        }

        scanner.close();
    }
}
