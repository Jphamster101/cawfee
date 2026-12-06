package org.example.casting;

public class Casting {
    void method() {
        System.out.println("Parent method");
    }
}


class Student extends Casting{
    int id;

    @Override
    void method() {
        System.out.println("Child method");
    }

}