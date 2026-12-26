import java.util.*;

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length; // Fixed: property, not method
        List<Integer> neg = new ArrayList<>();
        List<Integer> pos = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                neg.add(nums[i] * nums[i]); // Square immediately
            } else {
                pos.add(nums[i] * nums[i]);
            }
        }

        // Since neg was sorted from most negative to least negative,
        // its squares are in descending order, so we traverse it backwards.
        int[] res = new int[n];
        int i = neg.size() - 1;
        int j = 0;
        int k = 0;

        // Merge both lists in sorted order
        while (i >= 0 && j < pos.size()) {
            if (neg.get(i) < pos.get(j)) {
                res[k++] = neg.get(i--);
            } else {
                res[k++] = pos.get(j++);
            }
        }

        // Add any remaining elements
        while (i >= 0) {
            res[k++] = neg.get(i--);
        }
        while (j < pos.size()) {
            res[k++] = pos.get(j++);
        }

        return res;
    }
}
