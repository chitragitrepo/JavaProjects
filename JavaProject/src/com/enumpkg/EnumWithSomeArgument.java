package com.enumpkg;
enum Laptop1{
    ThinkPad(3000), Dell, MacBook(4000), Samsung(3500);

    private int price;

    private Laptop1(){// default constructor
        price = 500; // just setting some value to the object which had no price for it
    }

    private Laptop1(int price) {// parametrized constructor
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

public class EnumWithSomeArgument {
    public static void main(String[] args) {

        Laptop1 l = Laptop1.Samsung;
        System.out.println("type of laptop is - "+l+" - the price is : "+l.getPrice());

        // for getting all the values for the laptops from the enum
        for(Laptop1 lap : Laptop1.values()){
            System.out.println("type of laptop is - "+lap+" - the price is : "+lap.getPrice());
        }
    }
}
