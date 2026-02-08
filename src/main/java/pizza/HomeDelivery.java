package pizza;

public class HomeDelivery implements DeliveryStrategy {
    @Override
    public void deliver(Pizza pizza) {
        System.out.println("Delivery method: Home Delivery Selected. Your Pizza will arrive soon.");

    }
}
