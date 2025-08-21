
package exe4;


import java.util.Scanner;
public class bai7 {
public static void main(String[] args) {
        Scanner v = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = v.nextInt();

        System.out.print("Enter second number: ");
        int b = v.nextInt();

        System.out.print("Enter third number: ");
        int c = v.nextInt();

        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println("The maximum number is: " + max);

        
    }
}
