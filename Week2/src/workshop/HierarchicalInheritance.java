package workshop;

class HierarchyAnimal {
    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class HierarchyDog extends HierarchyAnimal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

class HierarchyCat extends HierarchyAnimal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {

        HierarchyDog dog = new HierarchyDog();
        HierarchyCat cat = new HierarchyCat();

        dog.sound();
        cat.sound();

    }
}