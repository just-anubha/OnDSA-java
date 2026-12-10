
class Solution {

    static boolean IsAllocation(int[] nums, int k, int mid) {

        int allocated_student = 1;
        int pages = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > mid) {
                return false;
            }

            if (pages + nums[i] > mid) {
                allocated_student++;
                pages = nums[i];
            } 
            else {
                pages += nums[i];
            }

            if (allocated_student > k) {
                return false;
            }
        }

        return true;
    }

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        for (int i = 0; i < nums.length; i++) {
            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        int res = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (IsAllocation(nums, k, mid)) {

                res = mid;
                high = mid - 1;

            } 
            else {
                low = mid + 1;
            }
        }

        return res;
    }
}
