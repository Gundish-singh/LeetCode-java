# Building With Sunlight  GFG

# Visible Buildings

## Problem Statement
Given an array `arr` representing the heights of buildings, count the number of buildings that are visible when viewed from the left side.

A building is visible if its height is greater than or equal to the maximum height of all previously visited buildings.

### Example

**Input:**
```text
arr = [7, 4, 8, 2, 9]
```

**Output:**
```text
3
```

**Explanation:**

- Building 7 is visible because it is the first building.
- Building 4 is not visible because 7 is taller.
- Building 8 is visible because it is greater than 7.
- Building 2 is not visible because 8 is taller.
- Building 9 is visible because it is greater than 8.

Therefore, the total number of visible buildings is **3**.

---

## Approach

1. Initialize `count = 0` to count visible buildings.
2. Initialize `maxHeight = -1` to keep track of the maximum height encountered so far.
3. Traverse the array from left to right using a `for` loop.
4. Check whether the current building's height is greater than or equal to `maxHeight`.
   - If true, increment `count`.
   - Update `maxHeight` with the current building's height.
5. Return `count`.

---


---

## Complexity Analysis

- **Time Complexity: O(n)**

  We traverse the array only once, where `n` is the length of the array.

- **Space Complexity: O(1)**

  We use only two extra variables (`count` and `maxHeight`). No extra array or data structure is required.

---

## Key Points

- We use the `maxHeight` variable to track the maximum building height encountered so far.
- A building is counted when its height is greater than or equal to the previous maximum.
- We update `maxHeight` only when a building is visible.
- The solution uses a single traversal and constant extra space.

## Approach Used
**Greedy Approach**

We make a decision at each position based on the maximum height encountered so far.