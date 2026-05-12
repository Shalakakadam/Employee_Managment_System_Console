package Methods;

public class Main {

    static void message(){
        System.out.println("Hello Java");
    }

    static void evenodd(int n){
        if(n%2==0){
            System.out.println("Even");
        }else{
            System.out.println("odd");
        }
    }

    static int square(int n){
        return n*n;
    }

    static int fact(int n){
        int fac=1;
        for(int i=1;i<=n;i++){
            fac*=i;
        }
        return fac;

    }

    public static void main(String[] args) {

        int n = 5;

        message();
        evenodd(n);
        System.out.println(square(n));
        System.out.println(fact(n));
    }
}
