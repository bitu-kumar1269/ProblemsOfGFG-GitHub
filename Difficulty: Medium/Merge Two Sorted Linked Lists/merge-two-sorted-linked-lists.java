/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        if(head1 == null) return head2;
        if(head2 == null) return head1;
        
        Node dummy = new Node(-1);
        Node temp = dummy;;
        
        while(head1 != null && head2 != null){
            if(head1.data < head2.data){
                temp.next = head1;
                head1 = head1.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;
        }
        temp.next =(head1 != null) ? head1 : head2;
        return dummy.next;
    }
}