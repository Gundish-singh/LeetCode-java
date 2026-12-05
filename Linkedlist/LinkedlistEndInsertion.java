class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        
        Node current = head;
        Node newNode =  new Node(x);
        
        if(head == null){
            return newNode;
        }
        
        while( current.next != null){
           current = current.next;
        }
           current.next = newNode;
           return head;
    }
}