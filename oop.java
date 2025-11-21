public class oop {
    public static void main(String[] args) {
        Animal generic = new Animal("Generic Animal");
        Dog dog = new Dog("Buddy", "Golden Retriever");

        generic.speak();
        dog.speak();
    }
}

class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void speak() {
        System.out.println(name + " makes a sound.");
    }
}

class Dog extends Animal {
    private String breed;

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    @Override
    public void speak() {
        System.out.println(name + " the " + breed + " barks.");
    }
}
