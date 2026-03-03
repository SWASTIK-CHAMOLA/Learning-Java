import java.util.Scanner;
public class multiplication_table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number for which you want to print the multiplication table: ");
        int num = sc.nextInt();
        int i = 1;
        while(i<11){
            System.out.println(num + " x " + i + " = " + (num*i));
            i++;
        }
        
        sc.close();
        
    }
}
