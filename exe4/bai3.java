
package exe4;

import java.util.Scanner;
public class bai3 {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in) ;
        System.out.println("nhap");
        int year = v.nextInt();
        if (year % 4 == 0 && year % 100!= 0){
            System.out.println("nam nhuan");
        }else {
            System.out.println("nam ko nhuan");
           
        }
        
        
    }
    
}

