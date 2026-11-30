class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int currSum = 0;
        
        // Stores (prefixSum -> frequency)
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0, 1);

        for (int num : nums) {
            currSum += num;
            
            // Check if (currSum - k) has occurred before
            if (prefixCounts.containsKey(currSum - k)) {
                count += prefixCounts.get(currSum - k);
            }
            
            // Record the current prefix sum
            prefixCounts.put(currSum, prefixCounts.getOrDefault(currSum, 0) + 1);

        }
        return count;
    }
}