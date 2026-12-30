package com.method.overloding;

public class AnimalMain
{
    public static void main(String args[])
    {
        System.out.println("----- DOG DETAILS -----");

        Dog d = new Dog();
        d.accept();
        d.show();

        System.out.println("\n----- TIGER DETAILS -----");

        Tiger t = new Tiger();
        t.accept();
        t.show();

        System.out.println("\n----- COW DETAILS -----");

        Cow c = new Cow();
        c.accept();
        c.show();
    }
}