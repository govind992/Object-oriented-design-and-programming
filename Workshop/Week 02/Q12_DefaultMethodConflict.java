interface A {
    default void show() {
        System.out.println("Show from interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Show from interface B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show();
        B.super.show();
    }
}

public class Q12_DefaultMethodConflict {
    public static void main(String[] args) {
        C c = new C();
        c.show();
    }
}
