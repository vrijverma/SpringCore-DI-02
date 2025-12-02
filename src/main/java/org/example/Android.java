package org.example;

public class Android  implements OperatingSystem{

    Android()
    {
        System.out.println("Android constructor-------");
    }
    @Override
    public int run() {
        return 1;
    }
}
