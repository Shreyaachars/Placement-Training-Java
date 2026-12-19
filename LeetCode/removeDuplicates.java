

public class removeDuplicates {

    public int removeDuplicates(int[] nums) {

        int unique = 0;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] != nums[unique]) {
                unique++;
                nums[unique] = nums[i];
            }
        }

        return unique + 1;
    }

    public static void main(String[] args) {

        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        removeDuplicates obj = new removeDuplicates();

        int k = obj.removeDuplicates(nums);

        System.out.println("k = " + k);

        System.out.print("Unique elements: ");
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}