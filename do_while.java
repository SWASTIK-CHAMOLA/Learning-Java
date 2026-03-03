public class do_while{
    public static void main(String[] args) {
        int b = 10;
        do {
            System.out.println("Value of b: " + b);
            b++;
        } while (b < 5); // The loop will execute at least once, even if the condition is false
    }
}