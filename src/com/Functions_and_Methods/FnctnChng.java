package com.Functions_and_Methods;

import java.util.Arrays;

public class FnctnChng {
    public static void main(String[] args) {
       int[] arr = {21, 23, 55, 82, 74};
        change(arr);
        System.out.println(Arrays.toString(arr));

     /*   String ch = "jayendra";
        changeStr(ch);
        System.out.println(ch);  */
    }
    static void change (int[] nums){
     nums[0] = 99;
    }

  /*  static void changeStr (String nm){
        nm = "Kasera"; */
    }


