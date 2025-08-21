
package exe4;


import java.util.Scanner;
public class bai4 {
public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        System.out.println("nhap t1");
        int num1 = v.nextInt();
        System.out.println("nhap t2");
        int num2 = v.nextInt();
        System.out.println("nhap + - * / ");
        char V = v.next().charAt(0);
        switch (V){
        case '+':
        System.out.println(num1 +"+" + num2 + "="+ (num1 + num2));
        break;
        case '-':
            System.out.println(num1 +"-"+num2 +"="+ (num1 -num2));
            break;
        case '*':
                System.out.println(num1 +"*"+ num2+ " = "+(num1 * num2));
                break;
        case '/':
          
        System.out.println(num1+ "/"+ num2 + "="+ (num1  / num2));
      
            break;
            
       
        
    }
  
    }
    
}

