package Strings;

public class removeduplicates {

    public static void main(String[] args) {
        String name="Shalaka";
        for(int i=0;i<name.length();i++){
            boolean visited=false;
            for(int j=0;j<i;j++){
                if (name.charAt(i)==name.charAt(j)) {
                    visited=true;
                    break;
                }                               
            }

            if (!visited) {
                System.out.print(name.charAt(i));
            }
        }
    }
}