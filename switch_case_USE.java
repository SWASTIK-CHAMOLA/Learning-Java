import java.util.Scanner;

public class switch_case_USE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.println("Enter your age: ");
        age = sc.nextInt();
        switch (age) {
            case 18:
                System.out.println("You are going to become an adult.");
                break;
            case 21:
                System.out.println("You are going to join the workforce.");
                break;
            case 60:
                System.out.println("You are going to get retired.");
                break;
            default:
                System.out.println("Enjoy your life.");
        
    }
    sc.close();
    }   
}