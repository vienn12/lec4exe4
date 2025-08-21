
package exe4;

import java.util.Scanner;

public class bai10 {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);

        System.out.print("Nhap do dai canh thu nhat: ");
        double a = v.nextDouble();
        System.out.print("Nhap do dai canh thu hai: ");
        double b = v.nextDouble();
        System.out.print("Nhap do dai canh thu ba: ");
        double c = v.nextDouble();
        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Day la tam giac deu.");
            } else if (a == b || a == c || b == c) {
                System.out.println("Day la tam giac can.");
            } else {
                System.out.println("Day la tam giac thuong.");
            }
        } else {
            System.out.println("Ba canh nay khong tao thanh tam giac.");
        }
    }
}
