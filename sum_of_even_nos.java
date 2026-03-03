import java.util.Scanner;
public class sum_of_even_nos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        System.out.print("Enter a number till which you want to find sum of even nos: ");
        int k = sc.nextInt();
        for( int i = 1; i <= k; i++){
            if(i % 2 == 0){
                a = a + i;
            }
        }
        System.out.println("Sum of even numbers from 1 to " + k + " is: " + a);

        sc.close();
    }
}
