class Solution {
    public int maxVowels(String s, int k) {
        if (s.length()<=1){
            return k;
        }
        int vc=0;
        
        for(int i=0;i<k;i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                vc++;
            }
        }
        int max=vc;
        for(int i=k;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                vc++;
            }
            if(s.charAt(i-k)=='a'||s.charAt(i-k)=='e'||s.charAt(i-k)=='i'||s.charAt(i-k)=='o'||s.charAt(i-k)=='u'){
                vc--;
            }
            max=Math.max(vc,max);
        }
        return max;
    }
}