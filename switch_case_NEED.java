import java.util.Scanner;
public class switch_case_NEED {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.println("Enter your age");
        age = sc.nextInt();
        
        if (age>=18) {
            System.out.println("You are eligible to vote");
        }
        else if(age>=12 && age<18) {
            System.out.println("You are a teenager");
        }
        else {
            System.out.println("You are a child");
        }


        sc.close();  // this code is an example of if-else ladder.
    }
}
