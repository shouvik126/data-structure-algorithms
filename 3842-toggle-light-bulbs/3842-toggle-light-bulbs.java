class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> b = new TreeSet<>();
        for (int k : bulbs) {
            if (b.contains(k)) {
                b.remove(k);
            } else {
                b.add(k);
            }
        }
        return b.stream().toList();
    }
}