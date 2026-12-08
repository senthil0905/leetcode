class Solution {
    public boolean isPalindrome(String s) {
       String  sample=s.toLowerCase();
        char[]arr=sample.toCharArray();
        int left=0;
        int right=sample.length()-1;
        boolean ans=true;
        while(left<right){
            if(!Character.isLetterOrDigit(arr[left])){
                left++;
            }
    else if(!Character.isLetterOrDigit(arr[right])){
                right--;
            }
            else{
                if(arr[left]==(arr[right])){
                    ans=true;
                    left++;
                    right--;
                }
                else{
                    ans=false;
                    break;
                }
            }
        }
        return ans;
        

    }
}