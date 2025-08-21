
package exe4;

import java.util.Scanner;
public class bai2   {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        System.out.println("nhap tuoi");
        int age = v.nextInt();
        if ( age >= 0 &&  age <= 12){
            System.out.println("tre em");
            
        }else if (age >= 13 && age <=19){
            System.out.println("thanh thieu nien");
        }else if (age >= 20 && age <= 59 ){
            System.out.println("nguoi lon");
        }else if (age >= 60){
            System.out.println("nguoi cao tuoi");
        }       
    }
    
}
