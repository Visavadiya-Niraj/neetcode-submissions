class TimeMap {
    static class Entry {
        String value;
        int timestamp;
        Entry(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }
    java.util.HashMap<String,List<Entry>> map;
    public TimeMap() {
        map = new java.util.HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new java.util.ArrayList<>());
        map.get(key).add(new Entry(value,timestamp));
    }
    
    
    public String get(String key, int timestamp) {

        if (!map.containsKey(key)) {
            return "";
        }

        List<Entry> list = map.get(key);

        int low = 0;
        int high = list.size() - 1;
        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid).timestamp <= timestamp) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (ans == -1) {
            return "";
        }

        return list.get(ans).value;
    }

}
