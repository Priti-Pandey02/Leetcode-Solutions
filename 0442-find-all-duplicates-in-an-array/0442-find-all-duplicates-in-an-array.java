class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n=nums.length;
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!set.add(nums[i])) {
                ans.add(nums[i]);
            }
        }

        return ans;
    }
}