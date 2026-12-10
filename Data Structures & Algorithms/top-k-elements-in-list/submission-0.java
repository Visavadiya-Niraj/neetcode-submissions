class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();
        for(int i=0;i<nums.length;i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        java.util.List<Integer> list = new java.util.ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));
        int[] result = new int[k];
        for(int i=0;i<k;i++) {
            result[i] = list.get(i);
        }
        return result;
    }
}
