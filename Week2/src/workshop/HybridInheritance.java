package workshop;

interface HybridFlyable {
    void fly();
}

class HybridAnimal {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends HybridAnimal implements HybridFlyable {

    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {

        Eagle eagle = new Eagle();

        eagle.eat();
        eagle.fly();

    }
}