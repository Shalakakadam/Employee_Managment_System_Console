package arrays;

public class kadane {
    public static void main(String[] args) {
        int[]arr={1,6,-8,-4,2,-7,8,7,-6};
        int currsum=arr[0];
        int maxsum=arr[0];

        for(int i=1;i<arr.length;i++){
            currsum=Math.max(arr[i], currsum+arr[i]);
            maxsum = Math.max(maxsum, currsum);
        }

        System.out.println(maxsum);
    }
}
