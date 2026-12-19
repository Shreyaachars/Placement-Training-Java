public class reverseBits {

    public int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>= 1;
        }

        return result;
    }

    public static void main(String[] args) {

        reverseBits obj = new reverseBits();

        int n = 43261596;

        System.out.println(obj.reverseBits(n));
    }
}