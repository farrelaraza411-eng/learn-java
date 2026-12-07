
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int round = 0;
        int sum = 0;
        while(true) {
            int number = Integer.valueOf(scanner.nextLine());
            if(number > 0) {
                round++;
                sum += number;
            }
            if(number == 0) {
                break;
            }
        }
        if(round == 0) {
            System.out.println("Cannot calculate the average");
        } else {
            double average = (double) sum/round;
            System.out.println(average);
        }
    }
}
