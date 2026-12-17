class Solution {
    public int minimumDifference(int[] nums, int k) {
       if(nums.length==1||k==1){
        return 0;
       }
       else{
        Arrays.sort(nums);
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int i=0;i<k;i++){
            sum=nums[k-1]-nums[0];
            min=Math.min(min,sum);
        }
        
        for(int i=1;i<=nums.length-k;i++){
            sum=nums[i+k-1]-nums[i];
             min=Math.min(min,sum);
        }
        return min;

       }
    }
}