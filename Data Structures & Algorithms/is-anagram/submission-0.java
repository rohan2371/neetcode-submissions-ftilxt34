class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n != m)
            return false;
        
        HashMap<Character,Integer> mp = new HashMap<>();

        for(char ch : s.toCharArray()){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }

        for(char ch : t.toCharArray()){
            if(!mp.containsKey(ch))
                return false;
            else 
            {
                mp.put(ch,mp.get(ch)-1);
            }
        }

        for(Map.Entry<Character,Integer> ele : mp.entrySet()){
            if(ele.getValue() != 0)
                return false;
        }

        return true;
        
    }
}
