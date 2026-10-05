# LeetCode 704 - Binary Search

## Problem

Given a sorted array of integers `nums` and a target value, find the index of the target in the array.

If the target is not present in the array, return `-1`.

---

## Approach

This solution uses the **Binary Search** technique.

Binary Search works only when the array is **sorted**.

Instead of checking every element one by one, we check the middle element and eliminate half of the search space in every step.

### Main idea

- Find the middle element.
- If the middle element is equal to the target, return its index.
- If the target is greater than the middle element, search in the right half.
- If the target is smaller than the middle element, search in the left half.
- Continue until the target is found or the search space becomes empty.

---

## Algorithm

1. Set `low = 0`.
2. Set `high = n - 1`.
3. Run a loop while `low <= high`.
4. Calculate the middle index:

```java
mid = low + (high - low) / 2;
```

5. Compare `target` with `nums[mid]`.
6. If `target == nums[mid]`, return `mid`.
7. If `target > nums[mid]`, move `low` to `mid + 1`.
8. If `target < nums[mid]`, move `high` to `mid - 1`.
9. If the loop finishes, return `-1`.

---

## Code Explanation

### `int n = nums.length;`

Stores the length of the array in `n`.

### `int low = 0;`

`low` represents the starting index of the current search range.

Initially, it is the first index of the array.

### `int high = n - 1;`

`high` represents the ending index of the current search range.

Initially, it is the last index of the array.

### `while(low <= high)`

The loop continues as long as there is a valid search range.

### `int mid = low + (high - low) / 2;`

Calculates the middle index.

This formula is preferred over:

```java
(low + high) / 2
```

because it helps avoid integer overflow for very large values.

### `if(target == nums[mid])`

Checks whether the middle element is equal to the target.

If yes, return the middle index.

### `else if(target > nums[mid])`

If the target is greater than the middle element, the target can only exist in the **right half** because the array is sorted.

Therefore:

```java
low = mid + 1;
```

### `else`

If the target is smaller than the middle element, search in the **left half**.

Therefore:

```java
high = mid - 1;
```

### `return -1;`

If the target is not found, return `-1`.

## Time Complexity

### O(log n)

In every iteration, Binary Search eliminates approximately half of the array.

## Space Complexity

### O(1)

No extra array or data structure is used.

