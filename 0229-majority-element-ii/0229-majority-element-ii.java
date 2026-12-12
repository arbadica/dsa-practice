class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        ArrayList<Integer> arr=new ArrayList<Integer>();
        HashMap<Integer, Integer> map = new HashMap<>();

        
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int x=nums.length/3;
        for (int num : map.keySet()) {
            if (map.get(num) > x) {
                arr.add(num);
            }
        }

        return arr;

    }
}