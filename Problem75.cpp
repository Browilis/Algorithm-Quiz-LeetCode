#include <vector>

class Solution {
public:
    void sortColors(std::vector<int>& nums) {
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Count the occurrences of each color
        for (int i = 0; i < nums.size(); i++) {
            if (nums[i] == 0) count0++;
            else if (nums[i] == 1) count1++;
            else if (nums[i] == 2) count2++;
        }

        // Overwrite the original array with the correct counts
        int index = 0;
        
        // Fill in the 0s (Red)
        while (count0 > 0) {
            nums[index++] = 0;
            count0--;
        }
        
        // Fill in the 1s (White)
        while (count1 > 0) {
            nums[index++] = 1;
            count1--;
        }
        
        // Fill in the 2s (Blue)
        while (count2 > 0) {
            nums[index++] = 2;
            count2--;
        }
    }
};