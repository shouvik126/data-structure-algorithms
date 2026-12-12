class Solution {
    public long maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;
        for (int num : nums) {
            int abs = Math.abs(num);
            if (abs > max) {
                secMax = max;
                max = abs;
            } else if (abs > secMax) {
                secMax = abs;
            }
        }
        return 1L * max * secMax * 100000L;
    }
}