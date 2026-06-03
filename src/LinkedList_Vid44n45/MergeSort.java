package LinkedList_Vid44n45;

import Arrays.MultidimnsionalArrayPrnt;
import Switch_and_Nested.NestedSwitch_3;

// sort the list https://leetcode.com/problems/sort-list/
// Using MergeSort First to sort the List
public class MergeSort {
    public ListNode sortList(ListNode head) {
            if (head == null || head.next == null){
                return head;
            }
            ListNode mid = getMid(head);
            ListNode left = sortList(head);
            ListNode right = sortList(mid);

            return merge(left , right);
    }

    ListNode merge(ListNode list1 , ListNode list2){
        ListNode dummyHead = new ListNode();
        ListNode tail = dummyHead;
        while (list1 != null && list2 != null){
            if (list1.val < list2.val){
                tail.next = list1;
                list1 = list1.next;
                tail = tail.next;
            }else {
                tail.next = list2;
                list2 = list2.next;
                tail = tail.next;
            }
        }
        tail.next = (list1 != null) ? list1 : list2; /* if (list1 != null) {
                                                                tail.next = list1;
                                                            } else {
                                                                tail.next = list2;
                                                            }  */
        return dummyHead.next;
    }

    ListNode getMid (ListNode head){
        ListNode midPrev = null;
        while (head != null && head.next!=null){
            if (midPrev == null) {
                midPrev = head;
            }else {
                midPrev = midPrev.next;
            } // This if-else statement can also be written as midPrev = (midPrev == null) ? head : midPrev.next;
                head = head.next.next;
        }
        ListNode mid = midPrev.next;
        midPrev.next = null;
        return mid;
    }


    class ListNode {
        int val;
        ListNode next;

        public ListNode() {
        }

         ListNode(int x){
            val = x;
            next = null;
        }
    }

    public static void main(String[] args) {
        LL first = new LL();
        LL second = new LL();
        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);

        LL ans = LL.merge(first,second);
        ans.display();

    }
}
