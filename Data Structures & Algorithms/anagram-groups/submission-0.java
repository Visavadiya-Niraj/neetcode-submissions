
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        java.util.HashMap<String, List<String>> map = new java.util.HashMap<>();

        for (String word : strs) {
            char[] chars = word.toCharArray();
            java.util.Arrays.sort(chars);

            String key = new String(chars);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}
