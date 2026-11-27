package bit_manipulation;

public class ClearLastIBits {
    public static void main(String[] args) {
        int num = 15;
        int bitMask = ~0 << 2;
        int newNum = num & bitMask;
        System.out.println(newNum);
    }
}
