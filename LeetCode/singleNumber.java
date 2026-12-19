public class singleNumber {

    public int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result ^= num;
        }

        return result;
    }

    public static void main(String[] args) {

        singleNumber obj = new singleNumber();

        int[] nums = {4, 1, 2, 1, 2};

        System.out.println(obj.singleNumber(nums));
    }
}