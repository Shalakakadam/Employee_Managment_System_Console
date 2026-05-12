package Strings;

// public class Palindrome {
//     public static void main(String[] args) {
//         String str="madam";
//         String rev="";

//         for(int i=str.length()-1;i>=0;i--){
//             rev+=str.charAt(i);
//         }

//         if(str.equals(rev)){
//             System.out.println("Its Palindrome");
//         }else{
//             System.out.println("Apsoos");
//         }

//     }
// }

//String palindrome

public class Palindrome{
    public static void main(String[] args) {
        String str = "madam";
        int s=0;
        int e=str.length()-1;
        boolean ispalindrome=true;

        while(s<e){
            if (str.charAt(s)!=str.charAt(e)) {
                ispalindrome = false;
                break;
            }
            s++;
            e--;
        }

        if (ispalindrome) {
            System.out.println("Palindrome");
        }else{
            System.out.println("Ullu");
        }
    }
}

//Palindrome no


// public class Palindrome{
//     public static void main(String[] args) {
//         int num=1214;
//         int original=num;
//         int rev=0;

//         while(num!=0){
//             rev=rev*10+num%10;
//             num/=10;
//         }

//         if(original==rev){
//             System.out.println("Palindrome");
//         }else{
//             System.out.println("Nope");
//         }

//         }
//     }
