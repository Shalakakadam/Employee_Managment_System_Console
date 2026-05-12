package arrays;

// finding the max element 

// public class traversal_1 {
//     public static void main(String[] args) {
//         int[] arr={2,1,4,6,5};
//         int max=arr[0];
//         for(int i=1;i<arr.length;i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }
//         }
//         System.out.println(max);
//     }
// }


// finding the min element

// public class traversal_1 {

//     public static void main(String[] args) {
//         int[] arr = {8,2,6,4,1,0,-7,-13,53,};
//         int min=arr[0];
//         for(int i=1;i<arr.length;i++){
//             if(arr[i]<min){
//                 min=arr[i];
//             }
//         }
//         System.out.println(min);
//     }
// }


//finding even and odd

// public class traversal_1 {

//     public static void main(String[] args) {
//         int[] arr={2,5,4,8,6,3,7,1};
//         for(int i=0;i<arr.length;i++){
//             if (arr[i]%2==0) {
//                 System.out.println("Even no: "+arr[i]);
//             }else{
//                 System.out.println("Odd no:  "+arr[i]);
//             }
//         }
//     }
// }

//finding count 

// public class traversal_1 {

//     public static void main(String[] args) {
//         int [] arr={1,5,3,2,7,5,9,6,4,5,3,2,4};
//         int target =5;
//         int ans=count(arr, target);
//         System.out.println(ans);
//     }

//     static int count(int[]arr,int target){
//         int count=0;
//         for(int i=0;i<arr.length;i++){
//             if (arr[i]==target) {
//                 count++;
//             }
//         }
//         return count;
//     }
// }

//reverse of array

// public class traversal_1 {

//     public static void main(String[] args) {
//         int[]arr={4,5,6,7,8,9,1,2,3};
//         int i;
//         for(i=arr.length-1;i>=0;i--){
//             System.out.println(arr[i]);
//         }
//     }
// }

// reverse a no 

// public class traversal_1{
//     public static void main(String[] args) {
//         int num = 123;
//         int rev = 0;

//         while(num>0){
//         rev = rev*10+num%10;
//         num /=10;
//         }
//         System.out.println("Reverse of num is " +rev );
//     }
// }

// reverse a String

// public class traversal_1{
//     public static void main(String[] args) {
//         // String name = "Shalaka";
//         // String rev = "";

//         // for(int i=name.length()-1;i>=0;i--){
//         //     rev=rev+name.charAt(i);
//         // }

//         // StringBuilder sb = new StringBuilder(name);
//         // sb.reverse();
//         // System.out.println("Reverse of num is " +sb );

//         char[] arr ="Shalaka".toCharArray();
//         int i = 0;
//         int j = arr.length-1;
//         while(i<j){
//             char temp = arr[i];
//             arr[i]=arr[j];
//             arr[j]=temp;
//             i++;
//             j--;
//         }
//         System.out.println(arr);
//     }
// }