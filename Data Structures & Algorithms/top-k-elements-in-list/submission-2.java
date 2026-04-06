class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> count = new HashMap<>();

        for(int ele : nums){
            count.put(ele,count.getOrDefault(ele,0)+1);
        }

        Queue<int[]> heap = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        for(Map.Entry<Integer,Integer> it : count.entrySet()){
            heap.offer(new int[]{
                it.getValue(),
                it.getKey()
            });

            if(heap.size()>k){
                heap.poll();
            }
        }

        int[] res = new int[k];
        for(int i=0;i<k;i++){
            res[i] = heap.poll()[1];
        }

        return res;



    }
}
