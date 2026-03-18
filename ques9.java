package workshop;
import java.util.Scanner;
public class ques9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int count = 0;
        int num = 2;
        int sum = 0;

        while (count < n) {
            sum = sum + num;
            num = num + 2;
            count++;
        }

        System.out.println("Sum of first " + n + " even numbers is: " + sum);

	}

}
