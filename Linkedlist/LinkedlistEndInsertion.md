# Insert a Node at the End of a Linked List

## Problem Statement

Given the head of a singly linked list and an integer `x`, insert a new node containing `x` at the end of the linked list.

Return the updated head of the linked list.

### Example

**Input:**
```text
Linked List: 10 → 20 → 30 → NULL
x = 40
```

**Output:**
```text
10 → 20 → 30 → 40 → NULL
```

**Explanation:**

A new node with value `40` is inserted at the end of the linked list.

---

## Approach

1. Create a new node with the given value `x`.
2. Initialize a pointer `current` to the head.
3. Check whether the linked list is empty.
   - If `head == null`, return the new node.
4. Traverse the linked list using a `while` loop until the last node is reached.
5. Connect the last node to the new node.
6. Return the original head.

## Complexity Analysis

- **Time Complexity: O(n)**

  We traverse the linked list to reach the last node, where `n` is the number of nodes.

- **Space Complexity: O(1)**

  We use only a few extra variables. No additional data structure is required.



## Key Learning

- Create a new node using `new Node(x)`.
- Handle the empty linked list separately.
- Use the `current` pointer to reach the last node.
- Connect the last node to the new node.
- Return the original head.

---

## Summary

An efficient way to insert a node at the end of a singly linked list using traversal and pointer manipulation.