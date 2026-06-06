class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> frequencyMap.get(b) - frequencyMap.get(a));
        pq.addAll(frequencyMap.keySet());
        
        List<Integer> resultList = new ArrayList<>();
        while (!pq.isEmpty() && resultList.size() < k) {
            resultList.add(pq.poll());
        }
        
        return resultList.stream().mapToInt(Integer::intValue).toArray();
    }
}
