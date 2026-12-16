class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashSet<Integer> set = new HashSet<>();

        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            // Remove elements outside the window
            while (right - left > k) {
                set.remove(nums[left]);
                left++;
            }

            // Check duplicate
            if (set.contains(nums[right])) {
                return true;
            }

            // Add current element
            set.add(nums[right]);
        }

        return false;
    }
}
