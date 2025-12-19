

//All of these are Wrapper classes.
public class WrapperDemo {
    public static void main(String[] args) {
        Integer i=new Integer(10);
        Integer a=Integer.valueOf(10);
        Integer b=10;


        Byte c=15;
        Byte d=Byte.valueOf("15");

        Byte bb=15;
        Byte e=Byte.valueOf(bb);

        Short f=Short.valueOf("123");

        Float g=12.3f;

        Float h=Float.valueOf("123");


        Double j=Double.valueOf(123.456);

        Character k=Character.valueOf('A');

        Boolean l=Boolean.valueOf("true"); 

        
    }
    
}


// Integer Class , AutoBoxing and AutoUnboxing(Wrapper)

// public class WrapperDemo {
//     public static void main(String[] args) {

//         int m1=15;
//             Integer m2=m1;     // autoboxing: int → Integer  
//             Integer m3=15;     // autoboxing again
//             System.out.println(m2.equals(m3));   // comparing values
       
        
//     }
    
// }

//Let us check static method

// public class WrapperDemo {
//     public static void main(String[] args) {

//         int m1=15;
//             Integer m2=Integer.valueOf("123");   //Decimal
//             Integer m3=Integer.valueOf("1010", 2);  //Binary to Decimal
//             Integer m4=Integer.decode("0xA7");    //HexaDecimal to decimal


//             System.out.println(m4);    //Line 1           
//             System.out.println(m3);    //Line2
//             System.out.println(Integer.parseInt("123"));  //Converting a String into a Integer 
            
        
//     }
    
// }



// Float, Character and Boolean Classes

// public class WrapperDemo{
//     public static void main(String[] args) {
//         Float a= 12.5f;
//         Float b=12.5f/0;

//         System.out.println(b.isInfinite());
        
//     }
// }

//NOT a Number
// public class WrapperDemo{
//     public static void main(String[] args) {
//         Float a= 12.5f;
//         Float b = (float)Math.sqrt(-1);  //it is not a No. , it is imaginary No.

//         System.out.println(b.isNaN());
        
//     }
// }