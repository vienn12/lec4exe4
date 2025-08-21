package exe4;

import java.util.Scanner;

public class bai6 {

    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);

        System.out.print("nhap (0 - 10): ");
        double score = v.nextDouble();

        if (score >= 9.0 && score <= 10.0) {
            System.out.println("Excellent");
        } else if (score >= 8.0 && score <= 8.9) {
            System.out.println("Good");
        } else if (score >= 6.5 && score <= 7.9) {
            System.out.println("Fair");
        } else if (score >= 5.0 && score <= 6.4) {
            System.out.println("Average");
        } else if (score < 5.0 && score >= 0) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid score!");
        }

    }
}
