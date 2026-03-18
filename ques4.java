package workshop;
import java.util.Scanner;
public class ques4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter age of person 1: ");
        int age1 = sc.nextInt();

        System.out.print("Enter age of person 2: ");
        int age2 = sc.nextInt();

        if (age1 > age2) {
            System.out.println("first one is the oldest");
            System.out.println("second one is the youngest");
        }
        else if (age2 > age1) {
            System.out.println("first one is the oldest");
            System.out.println("second one is the youngest");
        }
        else {
            System.out.println("Both might be of the same age");
        }

	}

}
