package pizza;

public class CheeseTopping extends ToppingDecorator {
    public CheeseTopping(Pizza pizza) {
        super(pizza);

    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return this.pizza.getCost() + 1.5;
    }
}
