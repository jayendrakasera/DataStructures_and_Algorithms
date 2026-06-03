package LinkedList_Vid44n45;

public class Main {
     public static void main(String[] args) {
        /*LinkedList<Integer> list = new LinkedList<>();
        list.add(34);
        list.add(49);
        System.out.println(list);*/ // this is done by self to check linked list

         // LL
         System.out.println("This is Singly Linked List");
         LL list = new LL();
         list.insertFirst(3);
         list.insertFirst(2);
         list.insertFirst(8);
         list.insertFirst(17);

         list.insertLast(99);

         list.insert(50, 3);

         list.display();
         System.out.println(list.deleteFirst());
         list.display();
         System.out.println(list.deleteLast());
         list.display();
         System.out.println(list.delete(2));
         list.display();

         list.insertRec(88,2);
         list.display();

        //DLL
         System.out.println("This is Doubly Linked List");
         DLL list1 = new DLL();
         list1.insertFirst(3);
         list1.insertFirst(8);
         list1.insertFirst(5);
         list1.insertFirst(17);

         list1.display();
         list1.insertFirst(13);
         list1.display();

         list1.insertLast(99);
         list1.display();

         list1.insert(8, 65);
         list1.display();

         //CLL
         System.out.println("This is Circular Linked List");
         CLL list3 = new CLL();
         list3.insert(3);
         list3.insert(5);
         list3.insert(8);
         list3.insert(9);
         list3.insert(13);

         list3.display();


         list3.delete(9);
         list3.display();
    }
}
