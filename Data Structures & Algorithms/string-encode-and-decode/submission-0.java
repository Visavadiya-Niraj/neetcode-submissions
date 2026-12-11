class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {    
        java.util.List<String> list = new java.util.ArrayList<>();
        int i =0;
        while(i < str.length()) {
            int j = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, j));
            int start = j + 1;                                 
            list.add(str.substring(start, start + length));
            i = start + length;
        }
        return list;
    }
}
