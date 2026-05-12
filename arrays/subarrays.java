package arrays;

//printing all subarrays 

// public class subarrays{
//     public static void main(String[] args) {
//         int[] sub={1,2,3,7,8,9,6};
//         int n=sub.length;
//         for(int i=0;i<n;i++){
//             for(int j=i;j<n;j++){
//                 for(int k=i;k<=j;k++){
//                     System.out.print(sub[k]);
//                 }
//                 System.out.println();
//             }
//         }
//     }
// }

//count subarrays with given sum


// public class subarrays{
//     public static void main(String[] args) {
//         int[]arr={1,2,3};
//         int n=arr.length;
//         int x=2;
//         int count =0;

//         for(int i=0;i<n;i++){
//             int sum=0;
//             for(int j=i;j<n;j++){
//                 sum+=arr[j];
//                 if(sum==x){
//                     count++;
//                 }
//             }
//         }
//         System.out.println(count);
//     }
// }


//brute force

// public class subarrays {
//     public static void main(String[] args) {
//         int[]arr={2,4,6,8,10};
//         int n=arr.length;
//         for(int i=0;i<n;i++){
//             int sum=0;
//             for(int j=i;j<n;j++){
//                 sum+=arr[j];
//                  System.out.println("Sum from "+i+" to "+j+" == " +sum);
//                 }
//             }
            
//         }
       
// }


// prefix subarray

// public class subarrays{
//     public static void main(String[] args) {
//         int[]arr={2,4,6,8,10};        
//         int n=arr.length;

//         int prefix[]=new int[n];
//         prefix[0]=arr[0];

//         for(int i=1;i<n;i++){
//             prefix[i]=prefix[i-1]+arr[i];
//         }

//         int l=1;
//         int r=4;
//         int sum;

//         if(l==0){
//             sum=prefix[r];
//         }else{
//             sum=prefix[r]-prefix[l-1];
//         }

//         System.out.println(sum);
//     }
// }