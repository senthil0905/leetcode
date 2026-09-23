class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int right=0;
        int count=0;
        int max=0;
        HashSet<Character> ans=new HashSet<>();
        while(right<s.length()){
            if(ans.contains(s.charAt(right))){
                ans.remove(s.charAt(left));
                left++;
                count--;
            }
            else{
                ans.add(s.charAt(right));
                right++;
                count++;
            }
            max=Math.max(count,max);
        }
        return max;

    }
}