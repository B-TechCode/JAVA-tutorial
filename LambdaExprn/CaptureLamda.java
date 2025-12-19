
/*Lambda exhibition can access local variable or capturre local variable 
only if they are final or
 they are never modified inside the method.
 
 1)We cannot Modifiy inside the lambda Expression
 2)We can Access instance variable and also modifiy them in lambda expression.
 3)Lambda expression have its own variable.
 */
// interface MyLambda{
//     public void display();

// }

// class Demo{
//     int temp=10;    //instance variable

//     public void method1(){
//         int count=0;
//         MyLambda ml=()->{

//         System.out.println("hi");
//         System.out.println("Bye"+(++temp));};   //here i have modified
//          ml.display();


//     }
// }
// public class CaptureLamda {
//     public static void main(String[] args) {
//         Demo d=new Demo();
//         d.method1();
        
//     }
    
// }


//Another problem
//Can we pass Lambda Expression as A Parameter?=YES.
interface MyLambda{
    public void display();

}
class UseLambda{
    public void callLambda(MyLambda ml){
        ml.display();
    }
}

class Demo{
    

    public void method1(){
        UseLambda ul=new UseLambda();    //we are passing a methid as an object
        ul.callLambda(()->{System.out.println("Hello");});

        


    }
}
public class CaptureLamda {
    public static void main(String[] args) {
        Demo d=new Demo();
        d.method1();
        
    }
    
}

