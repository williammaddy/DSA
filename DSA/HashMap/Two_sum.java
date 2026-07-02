# 1. Two Sum

## Approach

Use HashMap to store numbers and their indices.

For each element:

* Find complement = target - current number
* Check if complement already exists in map
* If exists, return indices
* Otherwise store current element in map

## Time Complexity

* O(n)

## Space Complexity

* O(n)

## Java Solution

```java id="w4c9tn"
import java.util.*;

class Solution {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {

            int need = target - nums[i];

            if(map.containsKey(need)) {
                return new int[]{map.get(need), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}
```
