class Solution {
    public double findMaxAverage(int[] nums, int k) {
       if(nums.length==1){
        return nums[0];
       }
        double sum =0;
        double max=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
                sum+=nums[i];
            }
            max=Math.max(sum/k,max);
            for(int i=k;i<nums.length;i++){
                sum+=nums[i];
                sum-=nums[i-k];
                max=Math.max(sum/k,max);
            }
        return max;
    }
}