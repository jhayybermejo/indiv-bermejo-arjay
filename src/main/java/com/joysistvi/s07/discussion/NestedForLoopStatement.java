package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {

    public static void main(String[] args) {
        // syntax

        /*
          for (){
               for (){

               }
            }
         */


        for (int i = 1; i <= 5; i++) {
            System.out.println(i);


            for (int j = 1; j <= 5; j++) {
                System.out.println("\t" + j++);
            }
        }
    }
}
