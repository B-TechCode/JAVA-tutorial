


//Constructor in Inheritance 

class Parent{
    public Parent(){
        System.out.println("Parent Coinstructor");

    }
}

class Child extends Parent{
    public Child(){
        System.out.println("Child Constructor");
    }
}


public class ConstructInherit {
    public static void main(String[] args) {
        // Parent p1=new Parent();
        Child c=new Child();
    }
    
}
