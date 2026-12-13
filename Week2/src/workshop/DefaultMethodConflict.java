package workshop;

interface A {
    default void show() {
        System.out.println("Default method from A");
    }
}

interface B {
    default void show() {
        System.out.println("Default method from B");
    }
}

class C implements A, B {

    @Override
    public void show() {
        A.super.show();
        B.super.show();
        System.out.println("Conflict resolved in class C");
    }
}

public class DefaultMethodConflict {
    public static void main(String[] args) {

        C obj = new C();
        obj.show();

    }
}