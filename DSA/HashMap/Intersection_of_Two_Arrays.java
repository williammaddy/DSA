# 349. Intersection of Two Arrays

## Approach

1. Store all elements of `nums1` in a HashSet
2. Traverse `nums2`
3. If element exists in set, add it to result set
4. Convert result set into array

Using HashSet automatically removes duplicates.

## Time Complexity

* O(n + m)

## Space Complexity

* O(n)

## Java Solution

```java id="k9x3tm"
import java.util.*;

class Solution {

    public int[] intersection(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> res = new HashSet<>();

        for(int num : nums1) {
            set.add(num);
        }

        for(int num : nums2) {

            if(set.contains(num)) {
                res.add(num);
            }
        }

        int[] arr = new int[res.size()];
        int i = 0;

        for(int num : res) {
            arr[i] = num;
            i++;
        }

        return arr;
    }
}
```
