//Chalega NI PER SOLUTION LEETCODE KA HN 1721 
//Swapping Nodes in a Linked List

public class SwappingNode1721 {
    public class ListNode {
             int val;
             ListNode next;
             ListNode() {}
             ListNode(int val) { this.val = val; }
             ListNode(int val, ListNode next) { this.val = val; this.next = next; }
         }

    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        ListNode second = head;
        ListNode current = head;
        
        
        for (int i = 1; i < k; i++) {
            first = first.next;
        }s
        
       
        ListNode kthNode = first;
        
       
        while (current != null) {
            if (k > 0) {
                k--;
            } else {
                second = second.next;
            }
            current = current.next;
        }
        
     
        int temp = kthNode.val;
        kthNode.val = second.val;
        second.val = temp;
        
        return head;
    }
}