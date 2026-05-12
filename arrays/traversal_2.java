package arrays;

public class traversal_2 {
public static void main(String[] args) {
    int[] arr={1,2,4,5,7,9,6,8};
    int max=Integer.MIN_VALUE;
    int sec=Integer.MIN_VALUE;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            sec=max;
            max=arr[i];
        }else if(arr[i]>sec && arr[i]!=max){
            sec=arr[i];
        }
    }
    System.out.println(sec); 
}
}

