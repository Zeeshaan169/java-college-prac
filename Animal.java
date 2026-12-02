// Parent class (superclass)
class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }

    void sound() {
        System.out.println(name + " makes a sound.");
    }
}

// Child class (subclass) inherits from Animal
class Dog extends Animal {

    Dog(String name) {
        super(name); // calls the parent constructor
    }

    // Method overriding
    @Override
    void sound() {
        System.out.println(name + " barks: Woof!");
    }

    // Method specific to Dog
    void fetch() {
        System.out.println(name + " is fetching the ball.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");

        dog.eat();    // inherited from Animal
        dog.sound();  // overridden in Dog
        dog.fetch();  // defined in Dog
    }
}