class Solution {
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1) return;

        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];   // Fixed: was assigning 'end' instead of nums[end]
            nums[end] = temp;
            start++;
            end--;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test case 1
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        solution.rotate(nums1, 3);
        System.out.print("Test 1: ");
        printArray(nums1); // Expected: [5, 6, 7, 1, 2, 3, 4]

        // Test case 2
        int[] nums2 = {-1, -100, 3, 99};
        solution.rotate(nums2, 2);
        System.out.print("Test 2: ");
        printArray(nums2); // Expected: [3, 99, -1, -100]

        // Test case 3: k larger than array length
        int[] nums3 = {1, 2};
        solution.rotate(nums3, 5); // 5 % 2 = 1
        System.out.print("Test 3: ");
        printArray(nums3); // Expected: [2, 1]
    }

    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}