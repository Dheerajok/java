import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int num = input.nextInt();

        if (num == 2 || num % 2 != 0 || num == 1) {

            System.out.println("prime number");

        }

        input.close();

    }

}
