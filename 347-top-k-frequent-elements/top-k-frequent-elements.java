class Solution {
    public int[] topKFrequent(int[] nums, int k) {
     HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Step 2: Convert map entries into list
        List<Map.Entry<Integer, Integer>> list =
            new ArrayList<>(map.entrySet());

        // Step 3: Sort by frequency (descending)
        list.sort((a, b) -> b.getValue() - a.getValue());

        // Step 4: Store top k elements
        int[] ans = new int[k];

        for(int i = 0; i < k; i++) {
            ans[i] = list.get(i).getKey();
        }

        return ans;
    }
}