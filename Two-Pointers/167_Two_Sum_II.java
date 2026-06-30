# 167. Two Sum II - Input Array Is Sorted

## Approach

Since the array is already sorted, we can use the Two Pointer technique.

* Start one pointer from the beginning (`left`)
* Start another pointer from the end (`right`)
* Calculate the sum

  * If sum == target → return indices
  * If sum < target → move left pointer forward
  * If sum > target → move right pointer backward

This reduces the time complexity to O(n).

## Time Complexity

* O(n)

## Space Complexity

* O(1)

## Java Solution

```java id="9blx1j"
class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int left = 0;
        int right = numbers.length - 1;

        while(left < right) {

            int total = numbers[left] + numbers[right];

            if(total == target) {
                return new int[]{left + 1, right + 1};
            }
            else if(total < target) {
                left++;
            }
            else {
                right--;
            }
        }

        return new int[]{};
    }
}
```
