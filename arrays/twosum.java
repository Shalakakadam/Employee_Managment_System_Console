package arrays;

import java.util.*;

public class twosum {
    public static void main(String[] args) {
        int[]arr={2,4,8,6,7,9,11,1};
        int target=10;

        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
        int complement=target-num;
        if (map.containsKey(complement)) {
            System.out.println("Pair="+complement+" "+num);
        }
        map.put(num, 1);
        }
    }
}




































    // int[]arr={2,4,8,6,7,9,11,1};
    //     int target=10;

    //     for(int i=0;i<arr.length;i++){
    //         for(int j=i+1;j<arr.length;j++){
    //             if (arr[i]+arr[j]==target) {
    //                 System.out.println(arr[i]+" + "+arr[j]+"="+target);
    //             }
    //         }
    //     }
