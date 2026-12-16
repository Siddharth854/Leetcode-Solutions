class Solution {
    public int longestSubarray(int[] arr) {
        int size = arr.length;
        int[] pref = new int[size];
        int[] suff = new int[size];
        int best = 1;

        for (int idx = 0; idx < size; idx++) {
            pref[idx] = (idx > 0 && arr[idx] >= arr[idx - 1]) ? pref[idx - 1] + 1 : 1;
            best = Math.max(best, pref[idx]);
        }

        for (int idx = size - 1; idx >= 0; idx--) {
            suff[idx] = (idx + 1 < size && arr[idx] <= arr[idx + 1]) ? suff[idx + 1] + 1 : 1;
        }

        for (int idx = 0; idx < size; idx++) {
            int leftRun = idx > 0 ? pref[idx - 1] : 0;
            int rightRun = idx + 1 < size ? suff[idx + 1] : 0;
            boolean canBridge = idx > 0 && idx + 1 < size && arr[idx - 1] <= arr[idx + 1];
            int candidate = canBridge ? leftRun + rightRun + 1 : Math.max(leftRun, rightRun) + 1;
            best = Math.max(best, candidate);
        }

        return best;
    }
}
