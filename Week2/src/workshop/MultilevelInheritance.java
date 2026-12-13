package workshop;

class MultiPerson {
    void displayInfo() {
        System.out.println("This is a person.");
    }
}

class MultiEmployee extends MultiPerson {
    void displayRole() {
        System.out.println("Role: Employee");
    }
}

class MultiManager extends MultiEmployee {
    void displayDepartment() {
        System.out.println("Department: Management");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {

        MultiManager manager = new MultiManager();

        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();

    }
}