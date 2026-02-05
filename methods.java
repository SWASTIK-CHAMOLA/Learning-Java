public class methods {
    public static void main(String[] args) {
        
        // method - a block of reusable code that is executed when it is called ()

        String name = "Aman";

        double result = square(5);
        System.out.println(result);

        HappyBirthday(name);
    }

    // Method to print birthday message
    static void HappyBirthday(String name) {
        System.out.println("Happy Birthday to you!");
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", name);
    }

    // Method to calculate square
    static double square(double num) {
        return num * num;
    }
}
