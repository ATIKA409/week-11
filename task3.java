interface Bike {
    void offer();

    default void details() {
        System.out.println("Bike details: Good mileage, sturdy build.");
    }
}

interface Scooty {
    void offer();

    default void details() {
        System.out.println("Scooty details: Lightweight, easy to handle.");
    }
}

class BuySomething implements Bike, Scooty {
    // Must implement offer() just once
    public void offer() {
        System.out.println("Special offers available on bikes and scooties!");
    }

    // Required to override details() to resolve ambiguity
    @Override
    public void details() {
        // To call both default methods:
        Bike.super.details();
        Scooty.super.details();
    }
}

public class task3 {
    public static void main(String[] args) {
        BuySomething buyer = new BuySomething();
        buyer.offer();
        buyer.details();
    }
}

