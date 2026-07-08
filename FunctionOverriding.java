class Parent {
    void display() {
        System.out.println("This is the display method of Parent class");
    }
}

class Child extends Parent {
    @Override
    void display() {
        System.out.println("This is the display method of Child class");
    }
}

public class FunctionOverriding {
    public static void main(String[] args) {
        Child child = new Child();
        child.display();
    }
}
