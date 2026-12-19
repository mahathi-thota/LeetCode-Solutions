class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        int[] temp = new int[n];
        int j = 0;

        // Copy last k elements first
        for(int i = n-k; i < n; i++) {
            temp[j++] = nums[i];
        }

        // Copy remaining elements
        for(int i = 0; i < n-k; i++) {
            temp[j++] = nums[i];
        }

        // Copy back to original array
        for(int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }
}