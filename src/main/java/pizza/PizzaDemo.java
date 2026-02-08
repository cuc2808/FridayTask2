package pizza;

import java.sql.SQLOutput;

public class PizzaDemo {
    public static void main(String[] args) {
        //Instance of Factory Pattern - - - The simple function of creating our Pizza
        PizzaFactory factory = new PizzaFactory();
//        Pizza veggiePizza = factory.createPizza("veggie");
//        factory.createPizza("MargheritA");
//
//        System.out.println(veggiePizza.getDescription() + " $" + veggiePizza.getCost());
//
//
//        //Instance of Decorator patterns - - - (Adding toppings) - "Decorates" our instances from Factory
//        ToppingDecorator veggieCheese = new CheeseTopping(veggiePizza);
//
//        System.out.println(veggieCheese.getDescription() + " $" + veggieCheese.getCost());
//
//        ToppingDecorator veggieCheesePep = new PepperoniTopping(veggieCheese);
//
//        System.out.println(veggieCheesePep.getDescription() + " $" + veggieCheesePep.getCost());
//
//        //Instance of Strategy Pattern - - - Place an order - How is the instances used.
//        Order pizzaOrder1 = new Order(veggieCheesePep);
//        pizzaOrder1.setDeliveryStrategy(new HomeDelivery());
//        pizzaOrder1.processOrder();

        // TODO: Create a pizza using the factory
        // TODO: Add some toppings (decorators)
        // TODO: Place an order with a delivery strategy

        InputReader input = new InputReader();

        //First Menu
        Pizza newPizza;

        System.out.println("What type of Pizza would you like?");
        System.out.println("1. Margherita");
        System.out.println("2. Veggie");
        System.out.println();
        System.out.println("Type any of the following numbers:");
        while (true) {
            int number = input.read();
            if (number == 1) {
                newPizza = factory.createPizza("Margherita");
                break;
            } else if (number == 2) {
                newPizza = factory.createPizza("Veggie");
                break;
            } else {
                System.out.println("Invalid input try again.");
            }
        }

        System.out.println("Add topping?");
        System.out.println("1. Cheese");
        System.out.println("2. Pepperoni");
        System.out.println();
        System.out.println("3. Done");
        System.out.println();
        System.out.println("Type any of the following numbers:");
        while (true) {
            int number = input.read();
            if (number == 1) {
                newPizza = new CheeseTopping(newPizza);
            } else if (number == 2) {
                newPizza = new PepperoniTopping(newPizza);
            } else if (number == 3) {
                break;
            } else {
                System.out.println("Invalid input try again.");
            }
        }

        Order pizzaOrderDemo = new Order(newPizza);

        System.out.println("How would you like it delivered?");
        System.out.println("1. Pickup");
        System.out.println("2. Drone Delivery");
        System.out.println("3. Home Delivery");
        System.out.println();
        System.out.println("Type any of the following numbers:");
        while (true) {
            int number = input.read();
            if (number == 1) {
                pizzaOrderDemo.setDeliveryStrategy(new Pickup());
                pizzaOrderDemo.processOrder();
                break;
            } else if (number == 2) {
                pizzaOrderDemo.setDeliveryStrategy(new DroneDelivery());
                pizzaOrderDemo.processOrder();
                break;
            } else if (number == 3) {
                pizzaOrderDemo.setDeliveryStrategy(new HomeDelivery());
                pizzaOrderDemo.processOrder();
                break;
            } else {
                System.out.println("Invalid input try again.");
            }
        }
    }
}
