/*
 * Main.java
 *
 * Demonstrates the difference between a CLASS (Car) and OBJECTS
 * (individual cars created from that class).
 *
 * Summary of what this program shows:
 *   1. A class is defined once; many objects can be created from it.
 *   2. Each object has its own state (field values).
 *   3. Changing one object does not change another object.
 *   4. Two objects with identical data are still two different objects.
 *   5. Two variables can refer to the SAME object.
 *   6. Static members belong to the class, not to any one object.
 *   7. Every object knows which class it came from.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== 1. One class, no objects yet ===");
        // The Car CLASS is already loaded and usable, but no car exists.
        // We can ask the CLASS a question through a static method:
        System.out.println("Cars built so far: " + Car.getCarsBuilt());
        System.out.println();

        System.out.println("=== 2. Creating objects from the class ===");
        // "new Car(...)" creates an OBJECT (an instance) in memory.
        // car1 and car2 are reference variables that point to those objects.
        Car car1 = new Car("Toyota", "Corolla", "Red");
        Car car2 = new Car("Honda", "Civic", "Blue");
        System.out.println("car1: " + car1.describe());
        System.out.println("car2: " + car2.describe());
        // Same blueprint, different data -> each object has its own state.
        System.out.println("Cars built so far: " + Car.getCarsBuilt());
        System.out.println();

        System.out.println("=== 3. Each object's state is independent ===");
        car1.accelerate(50);   // same method from the class ...
        car2.accelerate(20);   // ... but it acts on a different object
        car1.paint("Black");   // only car1 is repainted
        System.out.println("car1: " + car1.describe());
        System.out.println("car2: " + car2.describe() + "   <- unaffected by changes to car1");
        System.out.println();

        System.out.println("=== 4. Identical data, still two separate objects ===");
        Car car3 = new Car("Ford", "Focus", "White");
        Car car4 = new Car("Ford", "Focus", "White");
        // == compares object IDENTITY (are they the same object in memory?)
        System.out.println("car3 == car4 ? " + (car3 == car4)
                + "   (same class, same values, but two distinct objects)");
        System.out.println();

        System.out.println("=== 5. Two references, ONE object ===");
        Car sameCar = car1;    // no "new" -> no new object is created
        sameCar.brake(10);     // changes the object car1 also points to
        System.out.println("car1 == sameCar ? " + (car1 == sameCar));
        System.out.println("car1 speed after braking via 'sameCar': " + car1.getSpeed());
        System.out.println("Cars built so far: " + Car.getCarsBuilt()
                + "   (still 4 - assigning a reference builds nothing)");
        System.out.println();

        System.out.println("=== 6. Class-level (static) vs object-level data ===");
        // carsBuilt lives in the CLASS: one shared value for all objects.
        // speed/color live in each OBJECT: one value per car.
        System.out.println("Car.getCarsBuilt() (class)  = " + Car.getCarsBuilt());
        System.out.println("car2.getSpeed()    (object) = " + car2.getSpeed());
        System.out.println("car3.getSpeed()    (object) = " + car3.getSpeed());
        System.out.println();

        System.out.println("=== 7. Every object knows its class ===");
        // getClass() returns the class an object was created from.
        System.out.println("car1 is an instance of: " + car1.getClass().getSimpleName());
        System.out.println("car4 is an instance of: " + car4.getClass().getSimpleName());
        System.out.println("car1 instanceof Car ? " + (car1 instanceof Car));
        System.out.println("car1 and car4 share a class ? "
                + (car1.getClass() == car4.getClass()));
    }
}
