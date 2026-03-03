import java.util.Scanner;

public class mult_table_in_reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for which you want to print the multiplication table in reverse order: ");
        int num = sc.nextInt();
        int i = 10;
        while(i >= 1) {
            System.out.println(num + " x " + i + " = " + (num * i));
            i--;
        }
        
        
        
        
        
        
        
        sc.close();
        
    }
}
