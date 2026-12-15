import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[][] a=new int[n][2];
        for(int i=0;i<n;i++){
            a[i][0]=nums[i];
            a[i][1]=i;
        }
        Arrays.sort(a,(x,y)->Integer.compare(x[0],y[0]));
        int left=0;
        int right=n-1;
        while(left<right){
            long sum=(long)a[left][0]+a[right][0];
            if(sum==target){
                return new int[]{a[left][1],a[right][1]};
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
     return new int[] {};
    }
}