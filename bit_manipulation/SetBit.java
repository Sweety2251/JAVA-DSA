package bit_manipulation ;

public class SetBit {
    public static void main(String[] args) {
        int num = 5;
        int pos = 1;
        int bitMask = 1 << pos;

        int newNum = num | bitMask;
        System.out.println("New number is: "+ newNum);
    }
}
