import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grade = sc.nextInt();
        if (grade < 40) {
            System.out.println("F");

        } else if (grade <= 50) {
            System.out.println("D");

        } else if (grade <= 60) {
            System.out.println("C");

        } else if (grade <= 70) {
            System.out.println("B");

        } else if (grade <= 80) {
            System.out.println("A");

        } else if (grade <= 90) {
            System.out.println("E");

        } else if (grade <= 100) {
            System.out.println("O");

        } else {
            System.out.println("invalid");
        }

    }
}
