
package exe4;


import java.util.Scanner;
public class bai9  {
    public static void main(String[] args) {
        Scanner V = new Scanner(System.in);

        System.out.print("Nhap mot so: ");
        int num = V.nextInt();

      
        int v = (num >= 0) ? num : -num;

        System.out.println("Gia tri tuyet doi la: " + v);

      
    }
}