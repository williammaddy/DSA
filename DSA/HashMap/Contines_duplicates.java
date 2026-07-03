# 217. Contains Duplicate

## Approach

Use a HashSet to store visited numbers.

* Traverse the array
* If number already exists in set → duplicate found
* Return true
* Otherwise add number to set

## Time Complexity

* O(n)

## Space Complexity

* O(n)

## Java Solution

```java id="q7m4zk"
import java.util.*;

class Solution {

    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums) {

            if(set.contains(num)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }
}
```
