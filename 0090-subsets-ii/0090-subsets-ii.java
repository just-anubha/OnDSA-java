
class Solution {

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);

        findSubsets(0, nums, ans, new ArrayList<>());

        return ans;
    }

    public void findSubsets(int index, int[] nums,
                            List<List<Integer>> ans, List<Integer> ds) {

        // Base condition
        if(index == nums.length) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        // Pick
        ds.add(nums[index]);

        findSubsets(index + 1, nums, ans, ds);

        // Backtracking
        ds.remove(ds.size() - 1);

        // Not Pick
        int nextIndex = index + 1;

        while(nextIndex < nums.length &&
              nums[index] == nums[nextIndex]) {

            nextIndex++;
        }

        findSubsets(nextIndex, nums, ans, ds);
    }
}
