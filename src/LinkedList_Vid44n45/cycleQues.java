package LinkedList_Vid44n45;
// https://leetcode.com/problems/linked-list-cycle/
// Amazon and Microsoft question

        public class cycleQues {
            public boolean hasCycle(ListNode head) {
                ListNode fast = head;
                ListNode slow = head;

                while (fast != null && fast.next != null) {
                    fast = fast.next.next;
                    slow = slow.next;
                    if (fast == slow) {
                        return true;
                    }
                }
                return false;
            }

            // find length of the cycle
            public int lengthCycle(ListNode head) {
                ListNode fast = head;
                ListNode slow = head;

                while (fast != null && fast.next != null) {
                    fast = fast.next.next;
                    slow = slow.next;
                    if (fast == slow) {
                        // calculate the length
                        ListNode temp = slow;
                        int length = 0;
                        do {
                            temp = temp.next;
                            length++;
                        } while (temp != slow);
                            return length;
                    }
                }
                return 0;
            }

            // LeetCode que. 142 https://leetcode.com/problems/linked-list-cycle-ii/
            // find the start of the cycle

            public ListNode detectCycle(ListNode head) {
                int length = 0;
                ListNode fast = head;
                ListNode slow = head;

                while (fast != null && fast.next != null) {
                    fast = fast.next.next;
                    slow = slow.next;
                    if (fast == slow) {
                        length = lengthCycle(slow);
                        break;
                    }
                }
                if (length == 0) {
                    return null;
                }
                // find the start node
                ListNode  f = head;
                ListNode s = head;

                while (length >0){
                    s = s.next;
                    length--;
                }
                //keep moving forward and they will meet at cycle start
                while (f != s){
                    f=f.next;
                    s=s.next;
                }
                return s;
            }

            // Happy Number LeetCode que.202 https://leetcode.com/problems/happy-number/
            // Google question

            public boolean isHappy(int n){
                int slow = n;
                int fast = n;

                do {
                    slow = findSquare(slow);
                    fast = findSquare(findSquare(fast));
                }while (slow != fast);

                if (slow == 1){
                    return true;
                }
                return false;
            }

            private int findSquare(int number){
                int ans = 0;
                while (number > 0){
                    int rem = number % 10;
                    ans += rem * rem; // ans = ans + rem * rem;
                    number /= 10; // number = number/10;
                }
                return ans;
            }

            // Find the Middle of the Linked List https://leetcode.com/problems/middle-of-the-linked-list/

            public ListNode middleNode(ListNode head){
                ListNode s = head;
                ListNode f = head;
                while (f != null && f.next != null){
                    s = s.next;
                    f = f.next.next;
                }
                return s;
            }

            class ListNode {
                int val;
                ListNode next;
            }

        }


