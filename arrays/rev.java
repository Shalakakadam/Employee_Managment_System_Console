package arrays;
import java.util.*;
import java.lang.reflect.Array;
import java.util.Arrays;

public class rev {

  public static void main(String[] args) {
  String[] arr={"Mango","Banana","Strawberry","Apple","Kiwi"};
  for(int i=0;i<arr.length;i++){
    arr[i]=new StringBuilder(arr[i]).reverse().toString();
  }

  for(int s=0,e=arr.length-1;s<e;s++,e--){
    String temp=arr[s];
    arr[s]=arr[e];
    arr[e]=temp;

  }
  System.out.println(Arrays.toString(arr));
  }
}
