class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int num: nums)
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);

        // Min heap to maintain top k frequent elements
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> freqMap.get(a) - freqMap.get(b));

        for (int key: freqMap.keySet()) {
            pq.offer(key);
            if(pq.size() > k)
                pq.poll();
        }

        int[] result = new int[k];
        for (int i=0; i<k;i++){
            result[i] = pq.poll();
        }
        return result;
    }
}
