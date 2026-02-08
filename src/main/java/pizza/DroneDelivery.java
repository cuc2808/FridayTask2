package pizza;

public class DroneDelivery implements DeliveryStrategy {
    @Override
    public void deliver(Pizza pizza) {
        System.out.println("Delivery method: Drone Delivery Selected. Your Pizza will arrive soon.");

    }
}
