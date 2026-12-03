
class Solution {
    public Node insertAtFront(Node head, int x) {
        // code here
        Node newNode = new Node(x);
        newNode.next = head;
        head = newNode;
        return head;
    }
}