

//Parameterized Constructor

// class Parent{
//     Parent(){
//         System.out.println("Non-param of parent");
//     }

//     Parent (int x){
//         System.out.println("param of parent");
//     }
// }

// class Child extends Parent{
//     Child(){
//         System.out.println("Non-param of Child");

//     }
//     Child(int y){
//         System.out.println("Param of Child");
//     }    
// }
// public class ParameterConstruct {

//     public static void main(String[] args) {
//        Child c=new Child(20);
       
//     }
    
// }


//Taking Example of Rectangle

class Rectangle{
    int length; 
    int breadth;

    //Non param
    Rectangle(){        //1st this will executed becz in 1st parent class is exected, After that child class is executed
        length=breadth;
    }

    //param construct
    Rectangle(int l, int b){
        length=l;
        breadth=b;
    }
}

class Cuboid extends Rectangle{
    int height;

//Non parameterized
    Cuboid(){
        height=1;
    }

    //parameterized constructor
    Cuboid(int h){
        height=h;

    }

    //From here You can call the Rectangle parameter value directly

    Cuboid(int l, int b, int h){
        super(l,b);
        height=h;
    }

    int volume(){
        return length*breadth*height;
    }
}



public class ParameterConstruct{
    public static void main(String[] args) {
        Cuboid c=new Cuboid();
        System.out.println(c.volume());
        

    }
}