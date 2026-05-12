package arrays;
import java.util.*;

// public class tcs {
//     public static void main(String[] args) {
//         int[] arr = {77,88,4,56,8,11,2,36,74,84,25,68};
//         int max = arr[0];
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>max){
//                 max=arr[i];
//             }
//         }
//         System.out.println(max);
//     }
// }


// public class tcs{
//     public static void main(String[] args) {
//         int[] arr = {77,88,4,56,8,11,2,36,74,84,25,68};
//         int first = Integer.MIN_VALUE;
//         int second = Integer.MIN_VALUE;

//         for(int i=0;i<arr.length;i++){
//             if (arr[i]>first) {
//                 second=first;
//                 first=arr[i];
//             }else if (arr[i]>second && arr[i]!=first) {
//             second=arr[i];
//         }
//         }
//         System.out.println(second);
//     }
// }

// public class tcs{
//     public static void main(String[] args) {
//         int[] arr={10,25,98,41};
//         int mid=arr.length/2;

//         for(int s = mid, e=arr.length-1;s<e;s++,e--){
//             int temp = arr[s];
//             arr[s]=arr[e];
//             arr[e]=temp;
//         }
//         // int s=0;
//         // int e=arr.length-1;

//         // while(s<e){
//         //     int temp = arr[s];                                                   l
//         //     arr[s]=arr[e];
//         //     arr[e]=temp;

//         //     s++;
//         //     e--;
//         // }
//         System.out.println(Arrays.toString(arr));
//     }
// }

// public class tcs{

//     public static void reverse(int[]arr,int s,int e){
//         if(s>=e){
//             return;
//         }

//          int temp = arr[s];
//             arr[s]=arr[e];
//             arr[e]=temp;

//             reverse(arr, s+1, e-1);
//     }
//     public static void main(String[] args) {
//         int[] arr={10,25,98,41};
//         reverse(arr, 0, arr.length-1);
//         System.out.println(Arrays.toString(arr));
//     }
// }