// https://leetcode.com/problems/implement-queue-using-stacks/

package StacksAndQueues_Vid46;

import java.util.Stack;

public class QueueUsingStacks_1 {

    private Stack<Integer> first;
    private Stack<Integer> second;

    public QueueUsingStacks_1(){
        first = new Stack<>();
        second = new Stack<>();
    }

    public void add (int item){
        first.push(item);
    }

    public int remove() throws Exception{
      while (!first.isEmpty()){
          second.push(first.pop());
      }
          int removed = second.pop(); // this will remove the first item from the second stack

        while (!second.isEmpty()){
            first.push(second.pop());
        }
        return removed;
      }

      public int peek() throws Exception{
          while (!first.isEmpty()){
              second.push(first.pop());
          }
          int peeked = second.peek(); // this will remove the first item from the second stack

          while (!second.isEmpty()){
              first.push(second.pop());
          }
          return peeked;
      }

      public boolean isEmpty(){
        return first.isEmpty();
      }
    }