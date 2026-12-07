class Solution {

     boolean search(int x,int[] nums){
        for(int i=0;i<nums.length;i++){
        if(nums[i]==x){
          return true;
        }
      }
      return false;
     }
    public List<Integer> findMissingElements(int[] nums) {
      List<Integer> arr = new ArrayList<>();  

      Arrays.sort(nums);

      for(int i=nums[0];i<=nums[nums.length-1];i++){
        if(search(i,nums)==false){
          arr.add(i);
        }
      }
      return arr;
    }
}