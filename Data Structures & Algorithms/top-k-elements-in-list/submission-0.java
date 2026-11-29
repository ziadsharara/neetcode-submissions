class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer, Integer> topFrequents = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!topFrequents.containsKey(nums[i])) topFrequents.put(nums[i], 0);
            topFrequents.put(nums[i], topFrequents.get(nums[i]) + 1);
        }

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(topFrequents.entrySet());
        entries.sort(Map.Entry.<Integer, Integer>comparingByValue().reversed());

        int[] solution = new int[k];

        for (int i = 0; i < k; i++) {
            solution[i] = entries.get(i).getKey();
        }

        return solution;
    }
}
