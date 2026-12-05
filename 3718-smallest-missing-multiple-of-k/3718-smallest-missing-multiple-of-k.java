class Solution {
    public boolean search(int x,int[] nums){
          
          for(int i=0;i<nums.length;i++){
            if(nums[i]==x){
                return true;
            }
          }

          return false;
    }
    public int missingMultiple(int[] nums, int k) {
        int arr[]=new int[nums.length];
        int j=1;
        for(int i=0;i<nums.length;i++){
            arr[i]=k*j;
            j++;
        }
         if(nums.length==1 && nums[0]==k){
            return k*2;
         }
         int ans=(nums.length+1)*k;
        for(int i=0;i<nums.length;i++){
            if(search(arr[i],nums)==false){
            ans=arr[i];
            break;
            }
        }

      return ans;
        
    }
}