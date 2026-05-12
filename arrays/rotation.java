package arrays;

import java.util.Arrays;

public class rotation {

    public static void rotation(int[]arr,int s,int e){
        while(s<e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {30,25,41,88,47,1};
        int n=arr.length;
        int k = 2;
        k=k%n;


        rotation(arr, 0, n-1);
        rotation(arr, 0, k-1);
        rotation(arr, k, n-1);


        // rotation(arr, 0, k-1);
        // rotation(arr, k, n-1);
        // rotation(arr, 0, n-1);

        // rotation(arr, 0, n-1);
        // rotation(arr, 0, k-1);
        // rotation(arr, k, n-1);

        System.out.println(Arrays.toString(arr));
    }
}
