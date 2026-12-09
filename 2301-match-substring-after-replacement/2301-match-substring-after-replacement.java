class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] c : mappings) {
            map.computeIfAbsent(c[0], k -> new HashSet<>()).add(c[1]);
        }
        int m = s.length();
        int n = sub.length();
        for (int i = 0; i <= m - n; i++) {
            boolean found = true;
            for (int j = 0; j < n; j++) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);
                if (a != b && !map.getOrDefault(b, Collections.emptySet()).contains(a)) {
                    found = false;
                    break;
                }
            }
            if (found) {
                return true;
            }
        }
        return false;
    }
}