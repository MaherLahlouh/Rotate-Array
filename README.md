# Rotate Array

Given an integer array `nums`, rotate the array to the right by `k` steps, where `k` is a non-negative integer.

## Problem Description

You are given an array of integers and a number `k`. Your task is to rotate the array **in-place** to the right by `k` positions. This means that each element moves `k` positions to the right, and the elements that overflow from the end of the array wrap around to the beginning.

For example, rotating the array `[1, 2, 3, 4, 5, 6, 7]` to the right by `3` steps results in `[5, 6, 7, 1, 2, 3, 4]`.

The rotation must be performed **in-place**, meaning you should modify the input array directly without allocating another array of the same size.

## Examples

**Example 1:**  
Input: `nums = [1,2,3,4,5,6,7]`, `k = 3`  
Output: `[5,6,7,1,2,3,4]`

**Example 2:**  
Input: `nums = [-1,-100,3,99]`, `k = 2`  
Output: `[3,99,-1,-100]`

## Notes

- The value of `k` may be larger than the length of the array. In such cases, only the effective number of rotations (`k % length`) matters.
- The solution must modify the original array in-place and not return a new array.
- The input array will always contain at least one element.

## Hints

- Consider using array reversal as a strategy to achieve an efficient in-place rotation.
- Remember to handle cases where `k` is greater than the array length by using the modulo operator.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(1)