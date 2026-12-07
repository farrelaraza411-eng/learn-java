
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Last number? ");
        int number = Integer.valueOf(scanner.nextLine());
        int count = 0;
        for(int i = 1; i <= number; i++) {
            count += i;
        }
        System.out.println("The sum is " + count);
    }
}
