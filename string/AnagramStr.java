package string;

public class AnagramStr {

    public static boolean isAnagram(String str1,String str2) {
        boolean flag = false;
        for(int i=0;i<str1.length();i++){
            char ch1 = str1.charAt(i);
            for(int j=0;j<str2.length();j++){
                char ch2 = str2.charAt(j);
                // conditon
                if(ch1 == ch2){
                    flag = true;
                } else{
                    flag = false;
                }
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        String str1 = "race";
        String str2 = "care";
        System.out.println();
    }
}
