class Solution {

    static Map<Integer,Integer> sortByValue(Map<Integer,Integer>hmp)
    {
        List<Map.Entry<Integer,Integer>> list = new LinkedList<>(hmp.entrySet());
        Collections.sort(list,sortByMapValue);

        Map<Integer,Integer> res = new LinkedHashMap<>();

        for(Map.Entry<Integer,Integer> i : list){
            res.put(i.getKey(), i.getValue());
        }
        return res;

    }

    public static Comparator<Map.Entry<Integer,Integer>> sortByMapValue = ((Map.Entry<Integer,Integer> o1,Map.Entry<Integer,Integer>o2)->{
        // return o1.getValue().compareTo(o2.getValue()); // it is increasing order
        return o2.getValue().compareTo(o1.getValue()); // it is decreasing order
    });
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mp = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }        

        Map<Integer,Integer> hmp = sortByValue(mp);
        hmp.forEach((key,value)->{
            System.out.println(key+" "+value);
        });

        int[] res = new int[k];
        for(Map.Entry<Integer,Integer> it : hmp.entrySet()){
            if(k>0){
                res[k-1] = it.getKey();
                k--;
            }else
                break;
        }

        return res;
    }
}
