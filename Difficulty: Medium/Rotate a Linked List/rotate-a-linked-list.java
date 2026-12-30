/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    
    public Node rotate(Node head, int k) {
        // code here
        Node temp = head;
        
        for(int i=0; i<k; i++){
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = head;
            temp = temp.next;
            head = head.next;
            temp.next = null;
        }
        
        return head;
        
    }
}