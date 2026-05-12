package arrays;

import java.util.Arrays;

public class removedupliactes {

    public static int removedupliacte(int[]arr){
        // Arrays.sort(arr);
        int j=0;
        for(int i=1;i<arr.length;i++){
            if (arr[i]!=arr[j]) {
                j++;
                arr[j]=arr[i];
            }
        }
        return j+1;

    }
    public static void main(String[] args) {
        int[]arr={6,6,5,3,3,2,1,1};
        int len=removedupliacte(arr);
        for(int i=0;i<len;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
