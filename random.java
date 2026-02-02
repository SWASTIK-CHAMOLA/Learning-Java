import java.util.Random;

public class random {
    public static void main(String[] args) {
            Random random = new Random();

    int number1 = random.nextInt(1,6);
    System.out.println(number1);

    int number2 = random.nextInt(2,8);
    System.out.println(number2);

    int number3 = random.nextInt(3,100);
    System.out.println(number3);
    }

}
