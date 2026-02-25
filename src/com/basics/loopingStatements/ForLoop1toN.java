package com.basics.loopingStatements;

public class ForLoop1toN {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 1; i <= n; i++){
            System.out.print(i + "\t");
        }
        for (int i = 1; i >= n; i--){
            System.out.println(i + "\t");
        }
    }
}