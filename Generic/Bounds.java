
//No Parameter Explanation

// @SuppressWarnings("unchecked")
// class MyArray<T>{
//     T A[]=(T[]) new Object[10];
//     int length=0;

//     public void append(T v){
//         A[length++]=v;
//     }
//     public void display(){
//         for(int i=0; i<length; i++){
//             System.out.println(A[i]);
//         }
//     }
// }

// public class Bounds {
//     public static void main(String[] args) {
//         MyArray ma=new MyArray();

//         ma.append("Hi");
//         // ma.append(new Integer(10));
//         ma.append("Go");

//         ma.display();
        
//     }
    
// }


interface A{}
class B implements A{}
class C implements A{}

@SuppressWarnings("unchecked")

class MyArray<T extends A>{
    T A[]=(T[]) new Object[10];
    int length=0;

    public void append(T v){
        A[length++]=v;
    }
    public void display(){
        for(int i=0; i<length; i++){
            System.out.println(A[i]);
        }
    }
}

public class Bounds {
    public static void main(String[] args) {
        MyArray <A> ma=new MyArray<>();

       
        
    }
    
}
