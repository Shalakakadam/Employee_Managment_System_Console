package Strings;

public class removespace {
    public static void main(String[] args) {
        String str="Hello Shalaka";
        for(int i=0;i<str.length();i++){
            if (str.charAt(i)!=' ') {
                System.out.print(str.charAt(i));
            }
        }
    }
}
