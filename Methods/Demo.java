package Methods;

import java.util.*;

public class Demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a: ");
        int a=sc.nextInt();

        System.out.println("Please enter b: ");
        int b=sc.nextInt();
    
        Calculator calci = new Calculator();

        System.out.println("Please select your option");
        int res=sc.nextInt();

        switch (res) {
            case 1:
            System.out.println("Addition is: "+calci.add(a, b));
                break;
            case 2:
            System.out.println("Subtraction is: "+calci.sub(a, b));
                break;
            case 3:
            System.out.println("Multiplication is: "+calci.mul(a, b));
                break;
            case 4:
            System.out.println("Modulo is: "+calci.mod(a, b));
                break;
            case 5:
            System.out.println("Division is: "+calci.div(a, b));
                break;
            default:System.out.println("Not Applicable");
                break;
        }
        sc.close();
    }
}


class Calculator{
     int add(int a,int b){
        return a+b;
    }

     int sub(int a,int b){
        return a-b;
    }

     int mul(int a,int b){
        return a*b;
    }

     int mod(int a,int b){
        return a%b;
    }

     int div(int a,int b){
        if(b==0){
            System.out.println("Not valid");
            return 0;
        }
       return a/b;
    }
}
