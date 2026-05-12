package Hashmap;

import java.util.*;

public class duplicate {
    public static void main(String[] args) {
    int[]arr={1,5,3,6,8,7,21,1,2,6,5};

    HashSet<Integer>seen=new HashSet<>();
    HashSet<Integer>duplicate1=new HashSet<>();

    for(int num:arr){
        if (!seen.add(num)) {
            duplicate1.add(num);
        }
    }
    System.out.println(duplicate1);
}
}











// public static void main(String[] args) {
//         int[]arr={1,5,3,6,8,7,21,1,2,6,5};

//         HashMap<Integer,Integer>map=new HashMap<>();
//         for(int num:arr){
//             if (map.containsKey(num)) {
//                 System.out.println("Duplicate is:" +num);
//             }
//             map.put(num, 1);
//         }
//     }



// public static void main(String[] args) {
//         int[]arr={1,5,3,6,8,7,21,1,2,6,5};
      
//         for(int i=0;i<arr.length;i++){
//              for(int j=i+1;j<arr.length;j++){
//                 if (arr[i]==arr[j]) {
//                     System.out.println(arr[i]+" ");
//                      break;
//                 }
               
//              }
//         }
//     }