package Hashmap;

import java.util.HashMap;

public class nonrepeating {
    public static void main(String[] args) {

    int[]arr={1,5,7,8,9,3,1,4,5};

    HashMap<Integer,Integer>map=new HashMap<>();

    for(int num:arr){
        map.put(num, map.getOrDefault(num, 0)+1);
    }

    for(int num:arr){
        if (map.get(num)==1) {
            System.out.println("Nonrepeating are: "+num);
        }
    }
}
}