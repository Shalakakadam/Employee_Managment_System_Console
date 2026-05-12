package Hashmap;

import java.util.HashMap;
import java.util.HashSet;

public class freq {
    public static void main(String[] args){

        String name="Shalaka";

       HashMap<Character,Integer>map=new HashMap<>();

       for(char c:name.toCharArray()){
        map.put(c, map.getOrDefault(c,0)+1);
       }
       System.out.println(map);


        // int[]arr={1,2,3,6,4,1,2,5,3,4};
        // HashMap<Integer,Integer>map=new HashMap<>();

        // for(int num:arr){
        //     if (map.containsKey(num)) {
        //         map.put(num,map.get(num)+1);
        //     }else{
        //         map.put(num,1);
        //     }
        // }

        // System.out.println(map);
    }
}



