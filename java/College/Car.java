public class Car {
    // Private fields
     String make;
     String model;

    // Accessor method for make
    public String getMake() {
        return make;
    }

    // Mutator method for make
    public void setMake(String make) {
        this.make = make;
    }

    // Accessor method for model
    public String getModel() {
        return model;
    }

    // Mutator method for model
    public void setModel(String model) {
        this.model = model;
    }

    public static void main(String[] args) {
        // Create a new Car object
        Car myCar = new Car();

        // Using mutator methods to set values
        myCar.setMake("Toyota");
        myCar.setModel("Corolla");

        // Using accessor methods to get values
        System.out.println("Car Make: " + myCar.getMake());
        System.out.println("Car Model: " + myCar.getModel());
    }
}
