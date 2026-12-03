class Animal {
    Animal reproduce() {
        return new Animal();
    }

    void describe(String sound) {
        System.out.println("Animal sound: " + sound);
    }

    void describe(int numberOfSounds) {
        System.out.println("Number of sounds: " + numberOfSounds);
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {
        return new Dog();
    }

    void fetch() {
        System.out.println("Dog is fetching.");
    }
}

public class S3Q07 {
    public static void main(String[] args) {
        Animal animal = new Dog();
        Animal animalChild = animal.reproduce();
        Dog dog = new Dog();
        Dog dogChild = dog.reproduce();
        System.out.println("Animal reference result: " + animalChild.getClass().getSimpleName());
        System.out.println("Dog reference result: " + dogChild.getClass().getSimpleName());
        dogChild.fetch();
        dog.describe("woof");
        dog.describe(2);
    }
}
