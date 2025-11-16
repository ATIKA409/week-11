interface Printer {
    void connect();

    default void details() {
        System.out.println("Printer details: High-speed printing, wireless connectivity.");
    }
}

interface Scanner {
    void connect();

    default void details() {
        System.out.println("Scanner details: High-resolution scanning, auto-feed capability.");
    }
}

class MultiFunctionMachine implements Printer, Scanner {
    @Override
    public void connect() {
        System.out.println("MultiFunctionMachine connected as both printer and scanner.");
    }

    @Override
    public void details() {
        Printer.super.details();
        Scanner.super.details();
    }
}

public class task4 {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.connect();
        mfm.details();
    }
}

