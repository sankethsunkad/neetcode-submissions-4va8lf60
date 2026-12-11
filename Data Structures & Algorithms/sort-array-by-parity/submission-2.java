class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int low = 0;
        int n = nums.length;
        int high = nums.length - 1;

        while(low < high) {
            while(low < n && nums[low] % 2 == 0) {
                low++;
            }
            while(high >= 0 && nums[high] % 2 == 1) {
                high--;
            }
            if(low < n && high >= 0 && low < high) {
                int temp = nums[low];
                nums[low] = nums[high];
                nums[high] = temp;
                low++;
                high--;
            }
        }

        return nums;
    }
}