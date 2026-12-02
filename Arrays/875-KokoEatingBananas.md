# Koko Eating Bananas (LeetCode 875)

## Problem Statement

Given an array `piles`, where `piles[i]` represents the number of bananas in the ith pile, and an integer `h` representing the total hours available, find the minimum eating speed `k` such that Koko can finish eating all bananas within `h` hours.

- Koko can eat at a speed of `k` bananas per hour.
- She can eat from only one pile in an hour.
- If a pile has fewer than `k` bananas, she finishes that pile in less than one hour, but the hour is still counted as one complete hour.

Return the minimum possible eating speed. If it is impossible to finish all piles within `h` hours, return `-1`.



**Explanation:**

If Koko eats 4 bananas per hour:

- Pile 1: 3 bananas → 1 hour
- Pile 2: 6 bananas → 2 hours
- Pile 3: 7 bananas → 2 hours
- Pile 4: 11 bananas → 3 hours

Total hours = 1 + 2 + 2 + 3 = 8.

Therefore, the minimum eating speed is **4**.

---

## Approach: Binary Search on Answer

Instead of checking every possible eating speed, we use Binary Search to find the minimum valid speed.

### Step 1: Check Impossible Condition

```java
if(h < n){
    return -1;
}
```

If the available hours `h` are less than the number of piles `n`, finishing all piles is impossible because Koko needs at least one hour for each pile.

### Step 2: Find Maximum Pile

```java
int max = Integer.MIN_VALUE;

for(int i = 0; i < n; i++){
    max = Math.max(max, piles[i]);
}
```

The maximum pile size represents the highest possible eating speed needed.

### Step 3: Initialize Binary Search

```java
int low = 1;
int high = max;
int ans = max;
```

- `low = 1`: Minimum possible eating speed.
- `high = max`: Maximum possible eating speed.
- `ans = max`: Stores the minimum valid answer found so far.

### Step 4: Apply Binary Search

```java
while(low <= high){
    int mid = low + (high - low) / 2;

    if(check(piles, mid, h)){
        ans = mid;
        high = mid - 1;
    } 
    else {
        low = mid + 1;
    }
}
```

- If `check()` returns `true`, the current speed is sufficient. Store it and search for a smaller speed.
- If `check()` returns `false`, the current speed is too slow. Increase the speed.

### Step 5: Check Function

```java
private boolean check(int[] piles, int mid, int h){
    int n = piles.length;
    long timeTaken = 0;

    for(int j = 0; j < n; j++){
        timeTaken += piles[j] / mid;

        if(piles[j] % mid != 0){
            timeTaken += 1;
        }

        if(timeTaken > h){
            return false;
        }
    }
    return true;
}
```

This function calculates the total hours required at a particular eating speed.

- `piles[j] / mid` calculates complete hours.
- `piles[j] % mid != 0` checks whether extra time is needed for the remaining bananas.
- If `timeTaken > h`, the speed is not sufficient, so return `false`.
- Otherwise, return `true`.


## Complexity Analysis


**Time Complexity: O(n × log(max))**

- Finding the maximum pile takes O(n).
- Binary Search takes O(log(max)) iterations.
- Each call to `check()` takes O(n).

Therefore, total time complexity is O(n × log(max)).

**Space Complexity: O(1)**

We use only a few extra variables. No additional array or data structure is required.

---

## Key Points

1. This problem uses **Binary Search on Answer**.
2. We search for the minimum valid eating speed.
3. The `check()` function determines whether a particular speed is valid.
4. If a speed is valid, we try a smaller speed.
5. If a speed is invalid, we try a larger speed.
6. We use `long` for `timeTaken` to avoid integer overflow.

## Approach Used

**Binary Search on Answer + Greedy Checking**

The main idea is to search for the smallest eating speed that allows Koko to finish all piles within the given hours.