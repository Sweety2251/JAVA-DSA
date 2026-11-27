package bit_manipulation ;

public class GetBit {
    public static void main(String[] args) {
        int num = 5;
        int pos = 2;
        // bit masking according to the position of the bit 
        int bitMask = 1 << pos;

        if((num & bitMask) > 0){
            System.out.println("Bit was 1");
        } else{
            System.out.println("Bit was 0");
        }
    }
}
