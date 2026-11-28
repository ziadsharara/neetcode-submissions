class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hashNums = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];
            if (hashNums.containsKey(needed)) return new int[]{hashNums.get(needed), i};
            hashNums.put(nums[i], i);
        }
        return new int[]{};
    }
}
