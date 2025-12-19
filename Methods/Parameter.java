


public class Parameter {

    static void inc(int x){   //it is formal parameter(it increase the value)
        x++;
        System.out.println(x);
    }
    public static void main(String[] args) {
        int a=10, b=15;       //(this is actual parameter it will not modified)
        inc(a);
        System.out.println(a);
        
    }
    

    
}
