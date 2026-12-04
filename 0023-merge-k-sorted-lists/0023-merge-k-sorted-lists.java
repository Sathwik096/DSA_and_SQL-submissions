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
    static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode head;
        head = dummy;
        while(list1 != null && list2 != null){
            if(list1.val > list2.val){
                dummy.next = list2;
                list2 = list2.next;
            }
            else{
                dummy.next = list1;
                list1 = list1.next;
            }
            dummy = dummy.next;
        }
        while(list1 != null){
            dummy.next = list1;
            list1 = list1.next;
            dummy = dummy.next; 
        }
        while(list2 != null){
            dummy.next = list2;
            list2 = list2.next;
            dummy = dummy.next; 
        }
        return head.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head ;
        if(lists.length < 1)
            return null;
        head = lists[0];
        for(int i = 1 ; i < lists.length ; i++){
            head = mergeTwoLists(head , lists[i]);
        }
        return head;
    }
}