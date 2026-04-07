class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hmp = new HashMap<>();

        int max_count = 0;

        int j= 0;
        for(int i=0;i<s.length();i++){
            
            
            if(hmp.containsKey(s.charAt(i))){
                
                while(s.charAt(j) != s.charAt(i)){
                    hmp.remove(s.charAt(j));
                    j++;
                }

                if(i!=j){
                    if(hmp.containsKey(s.charAt(j)))
                    {
                        hmp.remove(s.charAt(j));
                        j++;
                    }
                    
                }
            }
            hmp.put(s.charAt(i),1);
            
            if(hmp.size() > max_count)
                max_count = hmp.size();
        }

        return max_count;
    }
}
