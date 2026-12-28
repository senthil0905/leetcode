class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        int dp[]=new int[n+1];
        dp[n]=1;
        for(int i=n-1;i>=0;i--){
            if(s.charAt(i)=='0')continue;
            dp[i]+=dp[i+1];//where dp[i] denotes the number of ways to decode string s from index i to n-1
            if(i!=n-1 &&(s.charAt(i)<'2' ||(s.charAt(i)=='2' && s.charAt(i+1)<='6')))dp[i]+=dp[i+2];
        }
        return dp[0];
    }
}