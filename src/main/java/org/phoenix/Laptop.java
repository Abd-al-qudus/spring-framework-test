package org.phoenix;

public class Laptop implements Computer {

    @Override
    public void readFromComputer(){
        System.out.println("reading from laptop");
    }
}
