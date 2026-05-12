package arrays;

public class linearsearch {

    public static void main(String[] args) {
        int[] arr ={2,87,8,5,45,54,88,31,81,1};
        int target=81;
        int ans= lin_search(arr, target);
        System.out.println(ans);

    }

    static int lin_search(int[]arr,int target){
        for(int i=0;i<arr.length;i++){
            if (arr[i]==target) {
               return i;
            }
        }
        return -1;
    }
}