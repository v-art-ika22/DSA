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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);int sum=0;int size1=0;int size2=0;
        ListNode temp1 = l1;int i=1;ListNode head = null;
        ListNode temp2 = l2;int prevCarry=0;   int newcarry=0; int s=0;
        while(temp1!=null&&temp2!=null){
             sum = temp1.val+temp2.val;
            ListNode node = new ListNode();
            dummy.next=node;
            if(i==1){
             head = node;
                i++;
            }
                s=sum;
                sum=sum%10;
                newcarry=s/10;
                
            node.val = sum+prevCarry;
             if (node.val > 9) {
                node.val = node.val % 10;
                newcarry += 1;
            }
            prevCarry=newcarry;
            dummy=dummy.next;
            temp1=temp1.next;
            temp2=temp2.next;
            size1++;
            size2++;

        }
        ListNode temp = (temp1==null)?temp2:temp1;
        while(temp!=null){
            sum = temp.val+prevCarry;
                s=sum;
                sum= sum%10;
                newcarry = s/10;
            
            ListNode node = new ListNode();
            dummy.next=node;
            node.val = sum;
            prevCarry = newcarry;
            temp=temp.next;
            dummy=dummy.next;
            size1++;
        }
        if(prevCarry>0){
            ListNode node = new ListNode();
            dummy.next=node;
            node.val=prevCarry;
        }
        return head;
    }
}