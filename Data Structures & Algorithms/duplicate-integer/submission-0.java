class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        HashMap<Integer, Integer> selected = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (selected.containsKey(nums[i])) return true;
            selected.put(nums[i], i);
        }
        return false;
    }
}