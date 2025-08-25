package com.OOPs.Inheritance.Composition.Classes;

import com.OOPs.Inheritance.Composition.Interface.Processor;
import com.OOPs.Inheritance.Composition.Interface.Storage;
import com.OOPs.Inheritance.Composition.Interface.screenSize;

import java.util.Scanner;

public abstract class Mobile implements screenSize, Processor, Storage {

    Scanner sc = new Scanner(System.in);

    @Override
    public void screenSize() {
        System.out.println("Enter Screen size of Mobile: ");
        int size = 0;
        try {
            size = Integer.parseInt(sc.nextLine());
        } catch(NumberFormatException e) {
            System.out.println("Enter valid Mobile Screen size !");
        }
        System.out.println("Screen size of Mobile = " + size);
    }

    @Override
    public void processor() {
        System.out.println("Enter Processor used in Mobile: ");
        String pro =  sc.nextLine();
        System.out.println("Processor used in Mobile = " + pro);
    }

    @Override
    public void storage() {
        System.out.println("Enter Mobile storage: ");
        String store =  sc.nextLine();
        System.out.println("Mobile storage = " + store);
    }

}
