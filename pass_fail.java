import java.util.Scanner;
public class pass_fail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Pass/Fail Checker!");
        System.out.println("You need 40% to pass, and in each subject minimum 33 marks");
        System.out.println("Enter your marks in subject 1: ");
        int marks = sc.nextInt();
        if (marks < 33) {
            System.out.println("Sorry, you have failed. Better luck next time.");
            sc.close();
            return;
        }
        System.out.println("Enter your marks in subject 2: ");
        int marks2 = sc.nextInt();
        if (marks2 < 33) {
            System.out.println("Sorry, you have failed. Better luck next time.");
            sc.close();
            return;
        }
        System.out.println("Enter your marks in subject 3: ");
        int marks3 = sc.nextInt();
        if (marks3 < 33) {
            System.out.println("Sorry, you have failed. Better luck next time.");
            sc.close();
            return;
        }
        int total = marks + marks2 + marks3;
        if (total >= 120) {
            System.out.println("Congratulations! You have passed.");
        } else {
            System.out.println("Sorry, you have failed. Better luck next time.");
        }

        sc.close();
    }
}
