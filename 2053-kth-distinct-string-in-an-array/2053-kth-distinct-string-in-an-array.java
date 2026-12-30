class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String str : arr) {
            if (map.containsKey(str)) {
                map.put(str, 2);
            } else {
                map.put(str, 1);
            }
        }
        int count = 0;
        for (String key : map.keySet()) {
            if (map.get(key) == 1) {
                count++;
                if (count == k) {
                    return key;
                }
            }
        }
        return "";
    }
}