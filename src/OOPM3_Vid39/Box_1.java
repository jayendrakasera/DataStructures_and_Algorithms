package OOPM3_Vid39;

import javax.swing.*;

public class Box_1 { // Properties of Inheritance

    double l;
    double w;
    double h;

    Box_1() {
        this.h = -1;
        this.l = -1;
        this.w = -1;
    }

    // cube
    Box_1(double side){
        this.w = side;
        this.h = side;
        this.l = side;
    }

    Box_1 (Box_1 old){
        this.h = old.h;
        this.l = old.l;
        this.w = old.w;
    }

    Box_1(double l, double w, double h){
        this.l = l;
        this.w = w;
        this.h = h;
    }
}
