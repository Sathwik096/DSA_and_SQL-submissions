class Solution {
    int[] suffix;

    // Method to create suffix max array
    public void suf(int[] arr, int n) {
        suffix = new int[n];
        suffix[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = Math.max(suffix[i + 1], arr[i]);
        }
    }

    // Method to calculate the total water stored
    public int trap(int[] arr) {
        int n = arr.length;
        if (n == 0) return 0; // Handle empty input
        suf(arr, n); // Fill suffix array

        int totalWater = 0;
        int preMax = arr[0];
        for (int i = 0; i < n; i++) {
            preMax = Math.max(preMax , arr[i]);
            int waterLevel = Math.min(preMax, suffix[i]);
            if (waterLevel > arr[i]) {
                totalWater += waterLevel - arr[i];
            }
        }
        return totalWater;
    }
}
