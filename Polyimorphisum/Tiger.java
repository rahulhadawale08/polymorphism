package com.method.overloding;

public class Tiger extends Animal
{
    String habitat;
    int speed;

    @Override
    public void accept()
    {
        super.accept();

        System.out.println("Enter Tiger Habitat:");
        habitat = sc.nextLine();

        System.out.println("Enter Tiger Speed:");
        speed = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void show()
    {
        super.show();

        System.out.println("Tiger Habitat: " + habitat);
        System.out.println("Tiger Speed: " + speed);
    }
}