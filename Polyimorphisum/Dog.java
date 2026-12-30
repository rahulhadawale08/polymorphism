package com.method.overloding;

public class Dog extends Animal
{
    String breed;
    String food;

    @Override
    public void accept()
    {
        super.accept();

        System.out.println("Enter Dog Breed:");
        breed = sc.nextLine();

        System.out.println("Enter Dog Food:");
        food = sc.nextLine();
    }

    @Override
    public void show()
    {
        super.show();

        System.out.println("Dog Breed: " + breed);
        System.out.println("Dog Food: " + food);
    }
}