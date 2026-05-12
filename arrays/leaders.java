package arrays;

public class leaders {

    public static void leader(int[]arr){

        int max=arr[arr.length-1];
        System.out.println("Max is:"+max);

        for(int i=arr.length-2;i>=0;i--){
            if (arr[i]>max) {
                max=arr[i];
                System.out.print(max+" ");
            }
        }
    }
    public static void main(String[] args) {
        int[]arr={16,17,4,3,5,2,74,86,25,1};
        leader(arr);
    }
}
