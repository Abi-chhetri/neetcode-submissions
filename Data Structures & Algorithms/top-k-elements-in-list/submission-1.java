class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int[] ans = new int[k];
        PriorityQueue<Map.Entry<Integer, Integer>> pq =
            new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

            pq.addAll(map.entrySet());

            int i=0;
            while(!pq.isEmpty() && i<k){
                Map.Entry<Integer,Integer> entry=pq.poll();
                ans[i]=entry.getKey();
                i++;
            }

            return ans;
    }
}
