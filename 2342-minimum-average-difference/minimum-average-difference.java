class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }

            long average = Math.abs(leftAvg - rightAvg);

            if (average < min) {
                min = average;
                index = i;
            }
        }

        return index;
    }
}