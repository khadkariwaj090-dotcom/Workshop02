package workshop;
import java.util.Scanner;
public class ques5 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Do you have a medical cause? (y/n): ");
        char answer = sc.next().charAt(0);

        if (answer == 'y') {
            System.out.println("You are not allowed to sit in the exam");
        }
        else if (answer == 'n') {
            System.out.println("You can sit in the exam");
        }

      
    }
}

