package com.OOPs.Inheritance.Composition.Classes;

public class Tablet extends Mobile {

    @Override
    public void screenSize() {
        System.out.println("Enter Screen size of Tablet: ");
        int size = 0;
        try {
            size = Integer.parseInt(sc.nextLine());
        } catch(NumberFormatException e) {
            System.out.println("Enter valid Tablet Screen size !");
        }
        System.out.println("Screen size of Tablet = " + size);
    }

    @Override
    public void storage() {
        System.out.println("Enter Tablet storage: ");
        String store =  sc.nextLine();
        System.out.println("Tablet storage = " + store);
    }

    @Override
    public void Processor() {
        System.out.println("Enter Processor used in Tablet: ");
        String pro =  sc.nextLine();
        System.out.println("Processor used in Tablet = " + pro);
    }
}
