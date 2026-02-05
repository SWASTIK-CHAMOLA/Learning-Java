import java.util.Scanner;

public class game_made {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the game!");

        String response = "";

        while (!response.equals("Q")) {
            System.out.println("You are playing the game.");
            System.out.println("Press Q to quit the game.");

            response = sc.next().toUpperCase();
        }

        System.out.println("You have quit the game. Thanks for playing!");
        sc.close();
    }
}
