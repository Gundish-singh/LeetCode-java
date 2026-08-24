# LeetCode 75 - Sort Colors

## Problem

Given an array nums containing only 0, 1, and 2, sort the array in-place so that objects of the same color are adjacent.

The order should be:

text
0 → 1 → 2


---

## Approach

This solution uses the *Bubble Sort* approach.

- Use two nested loops.
- Compare adjacent elements.
- If the current element is greater than the next element, swap them.
- After every pass, the largest unsorted element moves toward the end.
- Continue until the complete array is sorted.

---

## Algorithm

1. Find the length of the array and store it in n.
2. Run the outer loop from 0 to n-1.
3. Run the inner loop from 0 to n-2.
4. Compare nums[j] and nums[j+1].
5. If nums[j] > nums[j+1], swap them.
6. Continue until the array is sorted.

---

## Code Explanation

### int n = nums.length;

Stores the length of the array in n.

### for(int i = 0; i < n; i++)

This is the outer loop.

It controls the number of passes through the array.

### for(int j = 0; j < n-1; j++)

This is the inner loop.

It compares adjacent elements of the array.

### if(nums[j] > nums[j+1])

Checks whether the current element is greater than the next element.

If it is greater, the elements are in the wrong order.

### Swapping

java
int temp = nums[j];
nums[j] = nums[j+1];
nums[j+1] = temp;


The three statements swap the two elements.

For example:

text
Before: [2, 1]

After:  [1, 2]


---




---

## Time Complexity

### O(n²)

There are two nested loops.

- Outer loop runs approximately n times.
- Inner loop also runs approximately n times.

Therefore:

text
O(n × n) = O(n²)


---

## Space Complexity

### O(1)

The algorithm uses only one extra variable:

text
temp


No extra array or data structure is created.

Therefore:

text
O(1)


---


## Key Learning

- Learned the Bubble Sort technique.
- Learned how to compare adjacent elements.
- Learned how to swap two elements using a temporary variable.
- This solution sorts the array in-place.
- An optimized solution for this problem can achieve O(n) time using the *Dutch National Flag Algorithm*.

---

## Tags

- Array
- Sorting
- Bubble Sort
- In-Place
- Two Nested Loops
- Dutch National Flag (Optimal Approach)