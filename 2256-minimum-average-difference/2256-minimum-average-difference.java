class Solution {
    public int minimumAverageDifference(int[] nums) {
        long res = Integer.MAX_VALUE;
        int idx = 0;
        long sum = 0;
        int n = nums.length;
        for (int num : nums) {
            sum += num;
        }
        long ls = 0;
        for (int i = 0; i < n; i++) {
            ls += nums[i];
            long rs = sum - ls;
            int ln = i + 1;
            int rn = n - ln;
            long leftAvg = ls / ln;
            long rightAvg = i == n-1 ? 0 : rs / rn;
            long avg = Math.abs(leftAvg - rightAvg);
            if (avg < res) {
                res = avg;
                idx = i;
            }
        }
        return idx;
    }
}