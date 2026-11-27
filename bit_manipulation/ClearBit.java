package bit_manipulation;

public class ClearBit {
    public static void main(String[] args) {
        int num = 10;
        int bitMask = 1<<1;
        int newNum = num & (~bitMask);
        System.out.println(newNum);
    }
}
