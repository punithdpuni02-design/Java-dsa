package com.basics.oops.withoutConstructor;

public class Student {
    //Instance Variables
    int USN;
    String name;
    int marks;


    void evaluatemarks(){
        if (marks<45){
            System.out.println(name+"fail");
        }else{
            System.out.println(name+"passed");
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.USN=101;
        s1.name="mohith";
        s1.marks=50;
        Student s2 = new Student();
        s2.USN=102;
        s2.name="mithun";
        s2.marks=30;
        s1.evaluatemarks();
        s2.evaluatemarks();
    }
}
