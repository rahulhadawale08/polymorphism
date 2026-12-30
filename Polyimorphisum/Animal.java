package com.method.overloding;

import java.util.Scanner;

public class Animal
{
    String name;
    int age;
    String color;

    Scanner sc = new Scanner(System.in);

    public void accept()
    {
        System.out.println("Enter Animal Name:");
        name = sc.nextLine();

        System.out.println("Enter Animal Age:");
        age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Animal Color:");
        color = sc.nextLine();
    }

    public void show()
    {
        System.out.println("Animal Name: " + name);
        System.out.println("Animal Age: " + age);
        System.out.println("Animal Color: " + color);
    }
}