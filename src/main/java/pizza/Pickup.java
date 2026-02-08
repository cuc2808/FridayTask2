package pizza;

public class Pickup implements DeliveryStrategy {
    @Override
    public void deliver(Pizza pizza) {
        System.out.println("Delivery Method: Pickup. Pizza ready to pick up in a moment.");

    }
}
