package com.method.overloding;

public class Cow extends Animal
{
    String milkType;
    int milkQuantity;

    @Override
    public void accept()
    {
        super.accept();

        System.out.println("Enter Milk Type:");
        milkType = sc.nextLine();

        System.out.println("Enter Milk Quantity:");
        milkQuantity = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void show()
    {
        super.show();

        System.out.println("Milk Type: " + milkType);
        System.out.println("Milk Quantity: " + milkQuantity);
    }
}