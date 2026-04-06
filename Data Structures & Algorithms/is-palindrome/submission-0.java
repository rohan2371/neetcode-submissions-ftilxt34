class Solution {
    public boolean isPalindrome(String s) {
        String m ="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            // numbers 0-9 -> 48 to 57 ascii value
            // A-Z -> 65 to 90 ascii value
            // a-z -> 97 to 122 ascii value 
            if(ch>=48 && ch<=57)
                m+=ch;
            else if(ch>=65 && ch<=90)
                m+= Character.toLowerCase(ch);
            else if(ch>=97 && ch<=122)
                m+=ch;
                
        }

        int i=0,j=m.length()-1;
        while(i<j){
            if(m.charAt(i) != m.charAt(j))
                return false;

            i++;
            j--;
        }
        return true;
    }
}
