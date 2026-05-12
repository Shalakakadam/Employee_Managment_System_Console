package Strings;

public class Freq {
    public static void main(String[] args) {
        String name="Shalaka";
        for(int i=0;i<name.length();i++){
            int count=1;
            boolean visited=false;

            for(int k=0;k<i;k++){
                if(name.charAt(i)==name.charAt(k)){
                    visited=true;
                    break;
                }
            }

            if(visited)continue;
            for(int j=i+1;j<name.length();j++){
                if(name.charAt(i)==name.charAt(j)){
                    count++;

                }
            }
            System.out.println(name.charAt(i)+" = "+count);
        }
    }
}
