# Insert a Node at the Front of a Linked List

## Problem Statement

Given the head of a singly linked list and an integer `x`, insert a new node containing `x` at the beginning (front) of the linked list.

Return the updated head of the linked list.

### Example

**Input:**
```text
Linked List: 10 → 20 → 30 → NULL
x = 5
```

**Output:**
```text
5 → 10 → 20 → 30 → NULL
```

**Explanation:**

A new node with value `5` is inserted at the beginning of the linked list. The new node becomes the head.

---

## Approach

1. Create a new node with the given value `x`.
2. Connect the `next` pointer of the new node to the current head.
3. Update the head to point to the new node.
4. Return the updated head.


## Complexity Analysis

**Time Complexity: O(1)**

Insertion at the beginning requires only a few pointer updates. No traversal is needed.

**Space Complexity: O(1)**

Only one new node is created. The auxiliary space used by the algorithm is constant.

---

## Key Points

- A new node is created using `new Node(x)`.
- The new node points to the previous head.
- The head is updated to the new node.
- No traversal of the linked list is required.
- This operation works even when the linked list is empty (`head = null`).

## Approach Used

**Insertion at Beginning (Singly Linked List)**

We insert a new node before the current head and update the head pointer to make the new node the first node.