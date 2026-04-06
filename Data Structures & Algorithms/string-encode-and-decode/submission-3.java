class Solution {

    public String encode(List<String> strs) {
        String s = "";
        for(String ele : strs){
            int n = ele.length();
            s+=n+"#"+ele;
        }
        System.out.println(s);
        return s;
    }

    

    public List<String> decode(String str) {
        List<String>res = new ArrayList<>();
        int i = 0;
        char[] arr = str.toCharArray();
        int n = arr.length;
        while(i<n){
            if(arr[i]>=48 && arr[i]<=57)
            {
                String s = "";
                while(arr[i]>=48 && arr[i]<=57)
                {
                    s+=arr[i];
                    i++;
                }


                int len = Integer.parseInt(s);
                System.out.println("len : "+len);
                i+=1;
                String temp="";
                while(i<n && len>0){
                    temp+=arr[i];
                    i++;
                    len--;
                }
                res.add(temp);
            } else 
                 i++;
                
        }

        return res;
    }
}
