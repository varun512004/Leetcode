public class removeDuplicate {
    public static int removeDupli(int[] nums) {
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }
        }
        System.out.println("Array after removing duplicates: " + java.util.Arrays.toString(nums));
        return i+1;
    }
    public static void main(String args[]) {
        int nums[] = {1,1,2,2,3,4,4,5};
        System.out.println("Length of array after removing duplicates: " + removeDupli(nums));
    }
}