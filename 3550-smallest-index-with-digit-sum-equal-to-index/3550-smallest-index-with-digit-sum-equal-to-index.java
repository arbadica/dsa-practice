class Solution {

    int digSum(int x){
        int sum=0;

        while(x!=0){
            sum=sum+x%10;
            x=x/10;
        }

        return sum;
    }
    public int smallestIndex(int[] nums) {
        
        for(int i=0;i<nums.length;i++){

            if(digSum(nums[i])==i){
                return i;
            }
        }

        return -1;
    }
}