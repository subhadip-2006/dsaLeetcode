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
    public ListNode insertionSortList(ListNode head) {
        ArrayList<ListNode> arr = new ArrayList<>();
        ListNode temp = head;
        while(temp != null){
            arr.add(temp);
            temp = temp.next;
        }
        for(int i = 1 ; i < arr.size() ; i++){
             int j = i;
             while(j > 0 && arr.get(j).val < arr.get(j-1).val){
                int tem = arr.get(j).val;
                arr.get(j).val = arr.get(j-1).val;
                arr.get(j-1).val = tem;
                j--;
            }
        }
        return head;
    }
}