class Solution {
    public String kthDistinct(String[] nums, int k) {
        String[] arr = new String[nums.length];
        // LinkedHashMap preserves the order in which strings first appear
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int a = 0;
        for (String num : map.keySet()) {
            if (map.get(num) == 1) {
                arr[a++] = num;
            }
        }
if (k <= a) {
        return arr[k - 1]; 
    }
    return "";
    }
}