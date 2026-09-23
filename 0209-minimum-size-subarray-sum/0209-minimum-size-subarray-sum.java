class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int right=0;
        int sum=0;
        int min=nums.length+1;
        for(int i=0;i<nums.length;i++){
            sum+=nums[right];
            right++;
            while(sum>=target){
                min=Math.min(min,right-left);
            sum=sum-nums[left];
            left++;
             
        }
       
        }
         if(min>nums.length){
            return 0;
         }
        
        return min;
    }
    
}