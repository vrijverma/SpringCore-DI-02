package org.example;

public class Smartphone {

    // reference variable
    OperatingSystem operatingSystem;

    // setters method
    public void setOperatingSystem(OperatingSystem operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    // Constructor
    public Smartphone (OperatingSystem operatingSystem)
    {
        System.out.println("Object Injected  : by Constructor ");
        this.operatingSystem = operatingSystem;
    }

    // method
    public void operateOn()
    {
        int run = operatingSystem.run();
        if(run>0)
        {
            System.out.println("Working..");
        }
        else {
            System.out.println("Not Working..");
        }
    }

}
