package workshop;

class ConstructorAnimal {
    ConstructorAnimal() {
        System.out.println("Animal created");
    }
}

class ConstructorDog extends ConstructorAnimal {

    ConstructorDog() {
        super();
        System.out.println("Dog created");
    }
}

public class SuperConstructor {
    public static void main(String[] args) {

        ConstructorDog dog = new ConstructorDog();

    }
}