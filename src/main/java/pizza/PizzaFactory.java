package pizza;

public class PizzaFactory {
    protected Pizza createPizza(String type) {
        switch (type.toUpperCase()) {
            case "MARGHERITA":
                Pizza margheritaPizza = new MargheritaPizza();
                return margheritaPizza;
            case "VEGGIE":
                Pizza veggiePizza = new VeggiePizza();
                return veggiePizza;
            default:
                System.out.println("Pizza does not exist.");
                return null;
        }
    }
}
