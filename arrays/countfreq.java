package arrays;

public class countfreq {
    public static void main(String[] args) {
        int[]arr={5,5,4,3,3,3,2,2,1,1,1,0};
        for(int i=0;i<arr.length;i++){
            int count =1;
            if(arr[i]==-1)continue;

            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    arr[j]=-1;
                }
            }
            
            System.out.println(arr[i]+"->"+count+"  ");
        }
    }
}
