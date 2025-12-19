// Bounded Generic Class and Generic Method Example

interface A {}
class B implements A {}
class C implements A {}

@SuppressWarnings("unchecked")
class MyArray<T extends A> {
    T arr[] = (T[]) new Object[10];
    int length = 0;

    public void append(T v) {
        arr[length++] = v;
    }

    public void display() {
        for (int i = 0; i < length; i++) {
            System.out.println(arr[i]);
        }
    }
}

public class GenericMethod {

    // Bounded Generic Method: Only works with Number or its subclasses
    static <E extends Number> void show(E... list) {
        for (E x : list) {
            System.out.println(x);
        }
    }

    public static void main(String[] args) {
        // Using MyArray with types that implement A
        MyArray<B> list1 = new MyArray<>();
        list1.append(new B());
        list1.display();

        // Valid usage: Number types
        show(10, 20, 30);        // Integers
        show(12.5, 45.6);        // Doubles

        // Invalid usage: Uncommenting below will cause compile-time error
        // show("Hi", "Go", "Bye"); // ❌ String doesn't extend Number
    }
}
