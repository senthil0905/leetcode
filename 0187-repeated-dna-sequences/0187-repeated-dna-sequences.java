class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String>seen=new HashSet<>();
         HashSet  <String>result=new HashSet<>();
         for(int i=0;i<=s.length()-10;i++){
            String window=s.substring(i,i+10);
            if(seen.contains(window)){
                result.add(window);
            }
            else{
                seen.add(window);
            }
         }
         List<String> result1 = new ArrayList<>(result);
         return result1;

    }
}