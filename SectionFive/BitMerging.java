//Swapping two number by using XOR operation 

// public class BitMerging {
//     public static void main(String[] args) {
//        int a=10;
//        int b=15;
//        a=a^b;
//        b=a^b;
//        a=a^b;
//        System.out.println(a+ " "+b);   
//     }  
// }



//Masking and merging

public class BitMerging{
    public static void main(String[] args) {
        byte a=9,b=12;
        byte c;
        //these two value store in one variable

        c=(byte)(a<<4);
        c=(byte)(c|b);
        System.out.println((c&0b11110000)>>4);
        System.out.println(c&0b00001111);

    }
}