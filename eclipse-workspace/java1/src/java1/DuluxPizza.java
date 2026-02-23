package java1;

public class DuluxPizza extends Pizza {

    public DuluxPizza(boolean veg) {
        super(veg);

        if (veg) {
            basePizzaPrice = 550;
        } else {
            basePizzaPrice = 650;
        }

        this.price = basePizzaPrice;

      
        this.price += extraCheesePrice;
        this.price += extraToppingsPrice;
    }

 
    public void addExtraCheese() {
       
    }

    public void addExtraToppings() {
      
    }
}