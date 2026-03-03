import java.util.Scanner;

public class if_else {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    
        int a;
        System.out.println("Enter value of a");
        a = sc.nextInt();
        int b;
        System.out.println("Enter value of b");
        b = sc.nextInt();
        if(a>b) {
            System.out.println("a is greater than b");
        }
        else {
            System.out.println("b is greater than a");
        }
        sc.close();
    }
}
