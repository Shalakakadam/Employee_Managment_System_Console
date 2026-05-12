package Hashmap;

import java.util.HashMap;

public class twosum {
    public static void main(String[]args){
        int[]arr={2,4,5,7,8,9,14};
        int target=16;

        HashMap<Integer,Integer>map=new HashMap<>();

        int count=0;

        for(int num:arr){
            int compliment=target-num;
            if (map.containsKey(compliment)) {
                System.out.println("Pair= "+compliment+" "+num);
                // count+=map.get(compliment);
            }

            map.put(num, 1);
        }
        // System.out.println(count);
    }
}
