
package exe4;


import java.util.Scanner;
public class bai8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x coordinate: ");
        double x = sc.nextDouble();

        System.out.print("Enter y coordinate: ");
        double y = sc.nextDouble();

        if (x > 0 && y > 0) {
            System.out.println("diem nam goc t1");
        } else if (x < 0 && y > 0) {
            System.out.println("diem nam goc t2");
        } else if (x < 0 && y < 0) {
            System.out.println("diem nam goc t3");
        } else if (x > 0 && y < 0) {
            System.out.println("diem nam goc t4");
        } else if (x == 0 && y == 0) {
            System.out.println("diem nam tai goc toa do");
        } else {
            System.out.println("diem nam tren truc toa do");
        }

    }
}
