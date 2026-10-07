class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int max=0;
        HashSet<Character> se=new HashSet<>();
        for(int i=0;i<s.length();i++){
            while(se.contains(s.charAt(i))){
                se.remove(s.charAt(left));
                left++;
            }
            se.add(s.charAt(i));
            max=Math.max(max,se.size());
        }
        return max;
    }
}