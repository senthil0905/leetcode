class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[]pfreq=new int[26];
        for(int i=0;i<p.length();i++){
            pfreq[p.charAt(i)-'a']++;
        }
        int left=0;
        int[]winfreq=new int[26];
        List<Integer>ans=new ArrayList<>();
        for(int right=0;right<s.length();right++){
            winfreq[s.charAt(right)-'a']++;
            if(right-left+1==p.length()){
            if(Arrays.equals(pfreq,winfreq)){
                ans.add(left);
            }
            winfreq[s.charAt(left)-'a']--;
            left++;

        }}
        return ans;
    }
}