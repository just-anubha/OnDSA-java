
import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(0, nums, current, ans);

        return ans;
    }

    public void generate(int index, int[] nums,
                         List<Integer> current,
                         List<List<Integer>> ans) {

        // Base condition
        if (index == nums.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Not Pick
        generate(index + 1, nums, current, ans);

        // Pick
        current.add(nums[index]);
        generate(index + 1, nums, current, ans);

        // Backtrack
        current.remove(current.size() - 1);
    }
}
