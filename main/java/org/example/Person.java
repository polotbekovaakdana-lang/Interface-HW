package org.example;

abstract class Person {
    String name;

    void sayHello() {
        System.out.println("Hello" + name);
    }

    abstract void work();
}
