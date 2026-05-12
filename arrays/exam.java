package arrays;

import java.util.Arrays;

public class exam {
    public static void main(String[] args) {
        int[]arr={1,2,5,7,9,8,5};
        int start=0;
        int end=3;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
