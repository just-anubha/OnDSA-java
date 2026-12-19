import java.util.*;

class Solution {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(candidates);

        findcombination(0, candidates, target, ans, new ArrayList<>());

        return ans;
    }

    public void findcombination(int index, int[] candidates, int target,
                                List<List<Integer>> ans, List<Integer> ds) {

        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        if (index == candidates.length) {
            return;
        }

        // PICK
        if (candidates[index] <= target) {

            ds.add(candidates[index]);

            findcombination(index + 1, candidates,
                            target - candidates[index], ans, ds);

            ds.remove(ds.size() - 1);
        }

        // NOT PICK: skip duplicate values
        int nextIndex = index + 1;

        while (nextIndex < candidates.length &&
               candidates[nextIndex] == candidates[index]) {

            nextIndex++;
        }

        findcombination(nextIndex, candidates, target, ans, ds);
    }
}