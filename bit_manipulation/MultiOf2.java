package bit_manipulation;

// check whether number is multiple of 2 or not

public class MultiOf2 {
    public static void main(String[] args) {
        int num = 3;

        if((num & 1) == 0){
            System.out.println(num + " is multiple of 2");
        } else{
            System.out.println(num + " is not multiple of 2");
        }
    }
}
