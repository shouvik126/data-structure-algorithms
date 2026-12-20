class Solution {
    // Next smaller to left (index), -1 if none
    private int[] getNSL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }
    //Next smaller to right (index), n if none
    private int[] getNSR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = n-1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }
    // Next greater to left (index), -1 if none
    private int[] getNGL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
                st.pop();
            }
            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }
    // Next greater to right (index), -1 if none
    private int[] getNGR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                st.pop();
            }
            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }
    // Sum of all subarray minimums
    private long sumSubarrayMins(int[] arr, int n) {
        int[] NSL = getNSL(arr, n);
        int[] NSR = getNSR(arr, n);

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long left = i - NSL[i];
            long right = NSR[i] - i;
            sum += (long) arr[i] * left * right;
        }
        return sum;
    }

    // Sum of all subarray maximums
    private long sumSubarrayMaxs(int[] nums, int n) {
        int[] NGL = getNGL(nums, n);
        int[] NGR = getNGR(nums, n);
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long left = i - NGL[i];
            long right = NGR[i] - i;
            sum += (long) nums[i] * left * right;
        }
        return sum;
    }
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        // sum(max - min) = sum(max) - sum(min)
        return sumSubarrayMaxs(nums, n) - sumSubarrayMins(nums, n);
    }
}