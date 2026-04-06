class Solution {
    public boolean isValid(String s) {
        Stack<Character>st = new Stack<>();

        for(int i=0;i<s.length();i++)
        {
            char temp = s.charAt(i);
            if(temp == ']' || temp=='}' || temp==')')
            {
                if(st.size()> 0)
                    {
                        char last_element = st.peek();
                         if(last_element == '[' && temp == ']')
                                st.pop();
                        else if(last_element=='{' && temp == '}')
                            st.pop();
                        else if(last_element == '(' && temp== ')')
                            st.pop();
                        else 
                            return false;
                    } else
                        return false;

            } else {
               st.add(temp);
            }
        }


        return st.size() == 0 ? true: false;
    }
}
