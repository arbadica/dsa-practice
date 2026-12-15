class Solution {
    public int findMaxLength(int[] nums) {
        // Maps prefixSum -> first index where this sum occurred
        Map<Integer, Integer> prefixMap = new HashMap<>();
        
        // Base case: a sum of 0 exists before the array starts (at index -1)
        prefixMap.put(0, -1);
        
        int maxLength = 0;
        int prefixSum = 0;
        
        for (int i = 0; i < nums.length; i++) {
            // Treat 0 as -1 and 1 as +1
            prefixSum += (nums[i] == 1) ? 1 : -1;
            
            if (prefixMap.containsKey(prefixSum)) {
                // Subarray between first occurrence + 1 and i has a sum of 0
                int length = i - prefixMap.get(prefixSum);
                maxLength = Math.max(maxLength, length);
            } else {
                // Only store the earliest index to maximize subarray length
                prefixMap.put(prefixSum, i);
            }
        }
        
        return maxLength;
    }
}
