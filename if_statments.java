import java.util.Scanner;

public class if_statments {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Student Age Checker!");

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        
        scanner.nextLine();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
        }
        else{
            System.out.println("Name entered: " + name);
        }


        if (age <= 0) {
            System.out.println("Invalid age entered.");
        } 
        else if (age >= 18) {
            System.out.println("Hello " + name + ", you are a college student.");
        } 
        else {
            System.out.println("Hello " + name + ", you are a school student.");
        }

        scanner.close();
    }
}
