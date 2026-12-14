class Solution {
    public String reverseWords(String s) {
        StringBuilder sb= new StringBuilder();
        String[] words = s.split(" ");
        for(String a:words){
            if (sb.length() > 0) {
                 sb.append(" ");
                    }
            StringBuilder temp= new StringBuilder(a);
            temp=temp.reverse();
            sb.append(temp);
            
        }
        return sb.toString();
    }
}