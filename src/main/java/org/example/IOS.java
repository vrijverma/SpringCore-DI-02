package org.example;

public class IOS implements OperatingSystem {

    IOS()
    {
        System.out.println("IOS Constructor--------");
    }
    @Override
    public int run() {
        return 1;
    }
}
