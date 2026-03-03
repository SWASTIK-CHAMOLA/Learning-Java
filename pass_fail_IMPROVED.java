import java.util.Scanner;

public class pass_fail_IMPROVED {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int subjects = 3;
        int total = 0;
        boolean failed = false;

        System.out.println("Welcome to the Pass/Fail Checker!");
        System.out.println("You need 40% overall and minimum 33 marks in each subject.\n");

        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks for subject " + i + ": ");
            int marks = sc.nextInt();

            if (marks < 33) {
                failed = true;
            }

            total += marks;
        }

        double percentage = total / (double) subjects;

        if (failed) {
            System.out.println("\nResult: Failed (Less than 33 in at least one subject)");
        } 
        else if (percentage >= 40) {
            System.out.println("\nResult: Passed");
        } 
        else {
            System.out.println("\nResult: Failed (Overall percentage less than 40%)");
        }

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}