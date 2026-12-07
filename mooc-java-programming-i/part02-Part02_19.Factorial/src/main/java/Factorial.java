
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Give a number: ");
        int number = Integer.valueOf(scanner.nextLine());
        int sum = 1;
        int i = 1;
        while(i <= number) {
            sum *= i;
            i++;
        }
        System.out.println("Factorial: " + sum);
    }
}