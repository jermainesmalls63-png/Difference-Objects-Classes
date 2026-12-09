# Difference-Objects-Classes

A small Java project that explains and demonstrates the difference between **classes** and **objects** in object-oriented programming.

## What is a class?

A class is a blueprint, or a description of a *kind* of thing. It does not represent any single thing in the program; it describes what every thing of that kind will look like and what it will be able to do. In Java, a class lists the **fields** (the data each instance will hold), the **methods** (the behavior each instance will have), and the **constructors** (the instructions for building a new instance). A class is written once in source code, compiled once into a `.class` file, and loaded once by the JVM. It also acts as a **type**: when we write `Car myCar;`, the class `Car` tells the compiler what kind of value `myCar` may refer to.

A good analogy is an architect's floor plan for a house. The plan says there will be three bedrooms, a kitchen and a front door, but you cannot live in the plan.

## What is an object?

An object is a concrete *instance* of a class: an actual thing that exists in memory while the program runs. It is created from the class with the `new` keyword, which runs the constructor and reserves memory for that object's own copy of the fields. Every object has three characteristics:

- **State** – the current values of its fields (for example, a car's color is "Red" and its speed is 50 mph).
- **Behavior** – the methods it can perform, which come from its class (`accelerate()`, `brake()`).
- **Identity** – it is a distinct entity, separate from every other object, even one holding exactly the same values.

Going back to the analogy, objects are the actual houses built from the floor plan. Many houses can be built from one plan, each painted a different color and lived in by a different family.

## Conceptual differences

| Aspect | Class | Object |
|---|---|---|
| What it is | A blueprint, template, or type | A specific instance built from that blueprint |
| Nature | Logical, a definition | Physical, a real entity at run time |
| When it exists | Written at design time, loaded once when the program runs | Created at run time with `new`; destroyed by garbage collection when no longer referenced |
| Memory | Does not hold per-instance data; only its definition (and static members) is stored | Allocated on the heap, with its own copy of every instance field |
| How many | Declared once | Any number can be created from one class |
| State | Declares *which* fields exist, without specific values | Holds actual values for those fields, which can change |
| Behavior | Defines the methods | Invokes the methods; they act on that object's own data |
| Static vs. instance | `static` members belong to the class and are shared by all objects | Instance members belong to each object individually |
| Example | `class Car { ... }` | `Car car1 = new Car("Toyota", "Corolla", "Red");` |

In short, the class answers the question *"what is a car, and what can a car do?"*, while an object answers *"which car, and what is it doing right now?"*. A class is the cause and an object is the result: without a class there is nothing to create objects from, and without objects a class (aside from its static members) just sits as an unused definition.

Two points are often confused:

1. **A variable is not an object.** `Car car1` declares a *reference* variable. The object only comes into existence with `new Car(...)`. Writing `Car sameCar = car1;` creates no new object; it just gives a second name to the same one.
2. **Equal data does not mean the same object.** Two cars built with identical arguments are still two separate objects, so `car3 == car4` is `false`, because `==` compares identity, not contents.

## The demo program

The project contains two source files in `src/`:

- **`Car.java`** – the **class**. It declares instance fields (`make`, `model`, `color`, `speed`), a static field (`carsBuilt`) shared by the whole class, a constructor, and methods. Comments explain which parts belong to the class and which belong to each object.
- **`Main.java`** – creates several **objects** from `Car` and demonstrates, in seven numbered sections:
  1. The class exists and can be used before any object exists.
  2. Many objects are created from one class, each with its own data.
  3. Changing one object does not affect another.
  4. Two objects with identical data are still distinct (`==` is `false`).
  5. Two references can point to the same object.
  6. Static (class-level) data is shared; instance (object-level) data is not.
  7. Every object knows the class it was created from (`getClass()`, `instanceof`).

### How to compile and run

From the project root (requires JDK 8 or newer):

```bash
javac -d out src/*.java
java -cp out Main
```

In an IDE such as IntelliJ IDEA or Eclipse, open the folder as a project, mark `src` as the source root, and run `Main`.

### Sample output

```
=== 1. One class, no objects yet ===
Cars built so far: 0

=== 2. Creating objects from the class ===
car1: Red Toyota Corolla going 0 mph
car2: Blue Honda Civic going 0 mph
Cars built so far: 2

=== 3. Each object's state is independent ===
car1: Black Toyota Corolla going 50 mph
car2: Blue Honda Civic going 20 mph   <- unaffected by changes to car1

=== 4. Identical data, still two separate objects ===
car3 == car4 ? false   (same class, same values, but two distinct objects)

=== 5. Two references, ONE object ===
car1 == sameCar ? true
car1 speed after braking via 'sameCar': 40
Cars built so far: 4   (still 4 - assigning a reference builds nothing)

=== 6. Class-level (static) vs object-level data ===
Car.getCarsBuilt() (class)  = 4
car2.getSpeed()    (object) = 20
car3.getSpeed()    (object) = 0

=== 7. Every object knows its class ===
car1 is an instance of: Car
car4 is an instance of: Car
car1 instanceof Car ? true
car1 and car4 share a class ? true
```
