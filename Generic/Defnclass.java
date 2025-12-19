
//Explanation About Generi classes

// class Data<T>{
//         private  T obj;

//         public void setData(T v){
//             obj=v;
//         }
//         public T getData(){
//             return obj;
//         }
//     }

// public class Defnclass {
    
//     public static void main(String[] args) {
//         Data<String> d=new Data<>();
//         d.setData("Hi");

//         System.out.println(d.getData());
        
//     }
    
// }

//Explanation About Array
class MyArray<T>{
    T A[]=(T[]) new Object[10];
         int length =0;
         public void append(T v){
            A[length++]=v;
         }

         public void display(){
            for(int i=0; i<length; i++){
                System.out.println(A[i]);
            }
            
         }

        }    
public class Defnclass{
    public static void main(String[] args) {
        MyArray<Integer> ma=new MyArray<>();

        ma.append(10);
        ma.append(20);
        ma.append(30);

        ma.display();
         
    }
}