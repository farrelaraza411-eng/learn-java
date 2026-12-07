
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int number1 = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int number2 = Integer.valueOf(scanner.nextLine());
        int sum1 = number1 + number2;
        int sum2 = number1 - number2;
        int sum3 = number1 * number2;
        double sum4 = (double) number1 / number2;
        System.out.println(number1 + " + " + number2 + " = " + sum1 );
        System.out.println(number1 + " - " + number2 + " = " + sum2 );
        System.out.println(number1 + " * " + number2 + " = " + sum3 );
        System.out.println(number1 + " / " + number2 + " = " + sum4 );

    }
}
