package pizza;

public class PepperoniTopping extends ToppingDecorator {
    public PepperoniTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + ", Pepperoni";
    }

    @Override
    public double getCost() {
        return this.pizza.getCost() + 2;
    }
}
