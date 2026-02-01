import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String s = scanner.nextLine(); // read user input and store it in variable 
        System.out.println("Hello " + s); // output user input

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("Your are: " + age + " years old.");

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();
        System.out.println("Your GPA is: " + gpa);
        scanner.close();
    }
}
