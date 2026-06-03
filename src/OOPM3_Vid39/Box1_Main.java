package OOPM3_Vid39;

public class Box1_Main {
    public static void main(String[] args) {
            Box_1 box = new Box_1(4);

            Box_1 box1 = new Box_1(9.9, 4.5, 6.8);

            Box_1 box2 = new Box_1(box1); // will not give any output

        System.out.println(box.l + " " + box.w + " " + box.h);
        System.out.println(box1.l + " " + box1.w + " " + box1.h);
    }
}
