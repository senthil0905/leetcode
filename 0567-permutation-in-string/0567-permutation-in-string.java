class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character, Integer> dict = new HashMap<>();

        int i = 0, j = 0;

        for(int k = 0; k < s1.length(); k++){
            dict.put(s1.charAt(k),
                    dict.getOrDefault(s1.charAt(k), 0) + 1);
        }

        int uniqueCharacters = dict.size();

        while(j < s2.length()){

            if(dict.containsKey(s2.charAt(j))){

                dict.put(s2.charAt(j),
                        dict.get(s2.charAt(j)) - 1);

                if(dict.get(s2.charAt(j)) == 0)
                    uniqueCharacters--;
            }

            if(j - i + 1 == s1.length()){

                if(uniqueCharacters == 0)
                    return true;

                if(dict.containsKey(s2.charAt(i))){

                    dict.put(s2.charAt(i),
                            dict.get(s2.charAt(i)) + 1);

                    if(dict.get(s2.charAt(i)) == 1)
                        uniqueCharacters++;
                }

                i++;
            }

            j++;
        }

        return false;
    }
}