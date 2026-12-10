class Solution {
    public double findMaxAverage(int[] nums, int k) {
        if(nums.length==1 && nums[0]<=0){
            return nums[0];
        }
        double sum=0;
        double max=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        max=Math.max(max,(sum/k));//0.5
        for(int i=k;i<nums.length;i++){
            sum+=nums[i];
            sum-=nums[i-k];
        max=Math.max(max,(sum/k));//0.5
        }
       
        return max;

    }
}