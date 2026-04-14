class Solution {
    public int maximumGap(int[] nums) {
        // edge case need at least 2 numbers
        if (nums.length < 2) return 0;

        // find min and max
        int min = nums[0], max = nums[0];
        for (int n : nums) {
            min = Math.min(min, n);
            max = Math.max(max, n);
        }

        // if all numbers are same lol
        if (min == max) return 0;

        int n = nums.length;

        // figuring out bucket size and how many buckets we need
        // bucketSize means like smallest possible gap between consecutive elements
        //if we have n numbers spread between min and max , the avg gap is gonna be that
        //  we make each bucket smaller than the avg , also max gap can never be 
        //inside a buckets, its gonna be different buckets 
        // so only need to track each buckets min and max, then compare across buckets 
        // 0(n) space and time complexity 
        int bucketSize = Math.max(1, (max - min) / (n - 1));  // fixed: was missing
        int bucketCount = (max - min) / bucketSize + 1;        // fixed: was missing

        // each bucket stores the min and max of values that fall in it
        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] empty = new boolean[bucketCount];

        // fill buckets with empty values at start
        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);
        Arrays.fill(empty, true);

        // put each number into its bucket
        for (int num : nums) {
            int idx = (num - min) / bucketSize;
            bucketMin[idx] = Math.min(bucketMin[idx], num);
            bucketMax[idx] = Math.max(bucketMax[idx], num);
            empty[idx] = false;
        }

        // scan buckets and find max gap
        // gap is always BETWEEN buckets fs , never inside a bucket
        int maxGap = 0;
        int prevMax = bucketMax[0]; // we have to start from first non-empty bucket

        for (int i = 1; i < bucketCount; i++) {
            if (empty[i]) continue; // skip empty buckets
            
            // gap = current bucket min - previous bucket max
            maxGap = Math.max(maxGap, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }

        return maxGap;
    }
}