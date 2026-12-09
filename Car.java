/*
 * Car.java
 *
 * CLASS vs OBJECT -- this file defines a CLASS.
 *
 * A class is a BLUEPRINT (a template / a type). Writing this file does not
 * create any car. It only describes:
 *   - what data every Car will hold   (fields / attributes / state)
 *   - what every Car will be able to do (methods / behavior)
 *   - how a Car is built               (constructor)
 *
 * The class exists once, at compile time, as Car.class. No memory for a
 * particular car's color or speed is used until an OBJECT is created with
 * the "new" keyword (see Main.java).
 */
public class Car {

    // ---------------------------------------------------------------
    // INSTANCE FIELDS (belong to each OBJECT)
    // The class only DECLARES these. Every object gets its OWN copy,
    // so one car's color can be "Red" while another's is "Blue".
    // ---------------------------------------------------------------
    private String make;
    private String model;
    private String color;
    private int speed;          // current speed in mph

    // ---------------------------------------------------------------
    // STATIC FIELD (belongs to the CLASS itself)
    // There is only ONE copy, shared by all Car objects. It shows that
    // the class is a single thing, while objects are many separate things.
    // ---------------------------------------------------------------
    private static int carsBuilt = 0;

    // ---------------------------------------------------------------
    // CONSTRUCTOR
    // Part of the class definition. It is the "recipe" used by "new"
    // to turn the blueprint into a real object with specific values.
    // ---------------------------------------------------------------
    public Car(String make, String model, String color) {
        this.make = make;        // "this" refers to the OBJECT being built
        this.model = model;
        this.color = color;
        this.speed = 0;          // every new car starts parked
        carsBuilt++;             // class-level counter goes up for every object
    }

    // ---------------------------------------------------------------
    // INSTANCE METHODS (behavior)
    // Defined ONCE in the class, but they always run ON a specific
    // object and use THAT object's data.
    // ---------------------------------------------------------------
    public void accelerate(int amount) {
        speed += amount;         // changes only this object's speed
    }

    public void brake(int amount) {
        speed = Math.max(0, speed - amount);
    }

    public void paint(String newColor) {
        color = newColor;        // changes only this object's color
    }

    public String getColor() {
        return color;
    }

    public int getSpeed() {
        return speed;
    }

    public String describe() {
        return color + " " + make + " " + model + " going " + speed + " mph";
    }

    // ---------------------------------------------------------------
    // STATIC METHOD
    // Called on the CLASS (Car.getCarsBuilt()), not on an object,
    // because it reports on the class as a whole.
    // ---------------------------------------------------------------
    public static int getCarsBuilt() {
        return carsBuilt;
    }
}
