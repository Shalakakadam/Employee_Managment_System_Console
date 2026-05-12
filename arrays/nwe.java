package arrays;

import java.util.*;

public class nwe {
    public static void main(String[]args){
        int[]arr={1,5,3,4,9,7,8,3};
        int s=0;
        int e=arr.length-1;

        while(s<e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;

            s++;
            e--;

        }

        
            System.out.println(Arrays.toString(arr));
        
    }
}
























// normal reverse 

// for(int i=arr.length-1;i>=0;i--){
//             System.out.print(arr[i]);
//         }