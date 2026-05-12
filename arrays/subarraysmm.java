package arrays;

public class subarraysmm {
    public static void main(String[] args) {
        int[] arr={1,5,4,7,8,9};
        int target=9;
        int n=arr.length;
       

        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                 if (sum==target) {
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                  System.out.println();
            }
            }
         
        }
        
    }
}
