### Print Linked List

**1.** `Node curr = head;`

- `curr` initially points to the head node.

**2.** `while (curr != null)`

- We check whether `curr` is not equal to null.
- If `curr` becomes null, the loop stops.

**3.** `System.out.print(curr.data + " ");`

- We print the data of the current node.

**4.** `curr = curr.next;`

- We move `curr` to the next node.