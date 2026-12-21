# Remove Duplicates Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array **arr[]** containing positive integers, remove all duplicate elements from this array such that each element appears only once. Return an array containing these distinct elements in the same order as they appeared in the original array. **Examples :** 

```
Input: arr[] = [2, 2, 2, 2, 2]
Output: [2]
Explanation: After removing all the duplicates only one instance of 2 will remain i.e. [2] so modified array will contains 2 at first position and you should return array containing [2] after modifying the array.

``` ```
Input: arr[] = [1, 2, 4]
Output: [1, 2, 4]
Explanation: As the array does not contain any duplicates so you should return [1, 2, 4].
```

## Solution

**Language:** Java  
**Runtime:** 0.93 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T01:49:24.544Z  

```java
class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : arr) {
            if (result.isEmpty() || result.get(result.size() - 1) != num) {
                result.add(num);
            }
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-duplicate-elements-from-sorted-array/1)