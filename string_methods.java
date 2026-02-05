import java.util.Scanner;

public class string_methods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        if(str.equals("Swastik")){
            System.out.println("Your name can not be Swastik");
        } else {
            System.out.println("Your name is accepted");
        }

        
        System.out.println("Original String: " + str); //length of string
        int length = str.length();
        System.out.println("Length of String: " + length);
        str=str.toUpperCase();
        System.out.println("Uppercase String: " + str); //convert to uppercase
        str=str.toLowerCase();
        System.out.println("Lowercase String: " + str); //convert to lowercase
        str = str.trim();
        System.out.println("Trimmed String: '" + str + "'"); //trim whitespace
        str = str.replace("World", "Java");
        System.out.println("Replaced String: " + str); //replace substring

        scanner.close();

    }
}