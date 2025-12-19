

// interface MyLambda{
//     public void display(String str);
// }
// public class ParamDemo {
//     public static void main(String[] args) {
//         MyLambda m=(s)->{System.out.println(s);};

//         m.display("Kello world");
        
//     }
    
// }


interface MyLambda{
    public int add(int x, int y);
}
public class ParamDemo {
    public static void main(String[] args) {
        MyLambda m=(a,b)->{return a+b;};   //you not need to return it automatically return

       System.out.println(m.add(20,30));
        
    }
    
}