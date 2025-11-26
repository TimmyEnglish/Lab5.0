import java.util.Scanner;

public class Lab5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int counter = 0;
        boolean success = false;

        while (counter < 5) {
            String correct = sc.nextLine();
            String vasya = sc.nextLine();

            counter++;

            if (correct.equals(vasya)) {
                System.out.println("CORRECT");
                success = true;
                break;
            }

            System.out.println("INCORRECT " + counter);
        }

        if (!success) {
            System.out.println("Error");
        }
    }
}