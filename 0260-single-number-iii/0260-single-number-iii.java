class Solution {
    public int[] singleNumber(int[] nums) {
        int res[]=new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();

        
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int k=0;
        for (int num : map.keySet()) {
            if (map.get(num) != 2) {
                res[k++]=num;
            }
        }

        return res;
    }
}