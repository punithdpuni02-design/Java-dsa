package com.basics.conditionalStatements;

public class IfElseIfElse {
    public static void main(String[] args) {
        int x = 0;
        if(x>0){
            System.out.println(x+"positive integer");
        }else if(x<0) {
            System.out.println(x+"negative integer");
        }else{
            System.out.println("the number is 0");
        }
    }
}
