class Solution {
    public int maxArea(int[] height) {
        int start=0;
        int end=height.length-1;
        int maxhi=0;
        while(start<end){
            int width=end-start;
        int he =Math.min(height[start],height[end]);
        int area=he*width;
        maxhi=Math.max(maxhi,area);
            if(height[end]>height[start]){
                start++;
            }
            else{
                end--;
            }
            
        }
        return maxhi;

        
        
    }
}