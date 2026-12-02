/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
      
      if (head == null || head.next == null) return;

            // Step 1: Find middle element
            ListNode midElement = midElement(head);

            System.out.println("Middle element: " + midElement.val);

            // Step 2: Separate second half
            ListNode second = midElement.next;
            midElement.next = null;

            System.out.println("First half:");
            // printList(head);

            System.out.println("Second half:");
            // printList(second);

            // Step 3: Reverse second half
            ListNode prev = null;
            ListNode cur = second;
            ListNode next = null;

            while (cur != null) {
                next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }

            System.out.println("Reversed second half:");
            // printList(prev);

            // Step 4: Merge both halves
            ListNode first = head;
            second = prev;

            while (second != null) {

                ListNode firstNext = first.next;
                ListNode secondNext = second.next;

                first.next = second;
                second.next = firstNext;

                first = firstNext;
                second = secondNext;
            }

            System.out.println("Final reordered list:");
            // printList(head);
        
    }


    public ListNode midElement(ListNode head) {

            ListNode slow = head;
            ListNode fast = head;

            while (fast != null && fast.next != null) {

                slow = slow.next;
                fast = fast.next.next;
            }

            return slow;
        }

}
