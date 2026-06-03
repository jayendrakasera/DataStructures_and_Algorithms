package LinkedList_Vid44n45;

import java.util.zip.ZipFile;

public class InterviewQuestions {
    // Google, Microsoft, Facebook : https://leetcode.com/problems/reverse-linked-list-ii/
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (left== right){
            return head;
        }

        // skip the first left-1 nodes
        ListNode current = head;
        ListNode prev = null;
        for (int i = 0; current != null && i < left-1; i++) {
            prev = current;
            current = current.next;
        }

        ListNode last = prev;
        ListNode newEnd = current;

        // reverse between left and right
        ListNode next = current.next;
        for (int i = 0; current!= null && i < right - left +1; i++) {
            current.next = prev;
            prev = current;
            current = next;
            if (next!= null){
                next = next.next;
            }
        }

        if (last != null){
            last.next = prev;
        }else {
            head = prev;
        }
            newEnd.next = current;
            return head;
    }

    // linkedin, facebook, google, microsoft, amazon, apple
    // Palindrome linked list https://leetcode.com/problems/palindrome-linked-list/
    public boolean isPalindrome(ListNode head) {
        ListNode mid = middleNode(head);
        ListNode headSecond = reverseList(mid);
        ListNode reverseHead = headSecond;

        // compare both halves

        while (head != null && headSecond != null) {
            if (head.val != headSecond.val) {
                break;
            }
            head = head.next;
            headSecond = headSecond.next;
        }
        reverseList(reverseHead);

        return head == null || headSecond == null;
    }

    //LeetCode que. no. 206
    // https://leetcode.com/problems/reverse-linked-list/
    public ListNode reverseList(ListNode head) {
        if (head == null){
            return head;
        }
        ListNode prev = null;
        ListNode present = head;
        ListNode next = present.next;

        while (present != null){
            present.next = prev;
            prev = present;
            present = next;
            if (next != null){
                next = next.next;
            }
        }
        return prev;
    }

    //LeetCode que. no. 876
    // https://leetcode.com/problems/middle-of-the-linked-list/
    public ListNode middleNode(ListNode head){
        ListNode s = head;
        ListNode f = head;
        while (f != null && f.next != null){
            s = s.next;
            f = f.next.next;
        }
        return s;
    }


    // https://leetcode.com/problems/reorder-list/
    // Google, Facebook
    public void reorderList(ListNode head) {
        if( head == null || head.next == null){ // base condition : if list has no element or list has only one element
            return;
        }

        ListNode mid = middleNode(head);
        ListNode hf = head;
        ListNode hs = reverseList(mid);

        while (hf != null && hs != null){
            ListNode temp = hf.next;
            hf.next = hs;
            hf = temp;

            temp = hs.next;
            hs.next = hf;
            hs = temp;
        }

        // Next of tail to null
        if (hf != null){
            hf.next = null;
        }
    }

    // Google, Amazon, Facebook , Microsoft : https://leetcode.com/problems/reverse-nodes-in-k-group/
    // its also reversing <k end items -> modify it accordingly
    public ListNode reverseKGroup(ListNode head, int k){
        if (k <= 1 || head == null){
            return head;
        }

        // skip the first n-1 nodes
        ListNode current = head;
        ListNode prev = null;

        while (true){
            ListNode last = prev;
            ListNode newEnd = current;

            // reverse between left and right
            ListNode next = current.next;
            for (int i = 0; current!= null && i < k; i++) {
                current.next = prev;
                prev = current;
                current = next;
                if (next!= null){
                    next = next.next;
                }
            }

            if (last != null){
                last.next = prev;
            }else {
                head = prev;
            }
            newEnd.next = current;

            if (current == null){
                break;
            }
            prev = newEnd;
        }
        return head;
    }

    // Reverse alternate k nodes : https://www.geeksforgeeks.org/dsa/reverse-alternate-k-nodes-in-a-singly-linked-list/
    public ListNode reverseAlternateKGroup(ListNode head, int k){
        if (k <= 1 || head == null){
            return head;
        }

        // skip the first n-1 nodes
        ListNode current = head;
        ListNode prev = null;

        while (current != null){
            ListNode last = prev;
            ListNode newEnd = current;

            // reverse between left and right
            ListNode next = current.next;
            for (int i = 0; current!= null && i < k; i++) {
                current.next = prev;
                prev = current;
                current = next;
                if (next!= null){
                    next = next.next;
                }
            }

            if (last != null){
                last.next = prev;
            }else {
                head = prev;
            }
            newEnd.next = current;

            // skip the k nodes
            for (int i = 0; current!= null && i < k ; i++) {
            prev = current;
            current = current.next;
            }

        }
        return head;
    }

    // facebook, Twitter, Google : https://leetcode.com/problems/rotate-list/
    public  ListNode rotateRight(ListNode head, int k){
        if (k < 1 || head == null || head.next == null){
            return head;
        }

        ListNode last = head;
        int length = 1;
        while (last.next != null){
            last = last.next;
            length++;
        }

        last.next = head;
        int rotations = k % length;
        int skip = length - rotations;
        ListNode newLast = head;
        for (int i = 0; i < skip -1; i++){
            newLast = newLast.next;
        }

        head = newLast.next;
        newLast.next = null;

        return head;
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

}

