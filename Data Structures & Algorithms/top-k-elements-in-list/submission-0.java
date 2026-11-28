class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] freq = new List[nums.length + 1];
        for(int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        
         for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            if (freq[entry.getValue()] == null) {
                freq[entry.getValue()] = new ArrayList<>();
            }
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] res = new int[k];
        int index = 0;
        for (int i = freq.length - 1; i > 0 && index < k; i--) {
            if (freq[i] != null) {
                for (int n : freq[i]) {
                    res[index++] = n;
                    if (index == k) {
                        return res;
                    }
                }
            }
        }
        return res;
    }
}
