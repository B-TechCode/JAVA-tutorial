

//Expalnation About Msath Classes 
public class MathDemo {
    public static void main(String[] args) {
         
        //It will GHive Abosulte Value
        System.out.println("Absolute :");
        System.out.println(Math.abs(-123));

        //It beleive in Giving Perfect Result
        System.out.println("Absolute :");
        System.out.println(StrictMath.abs(-123));

        //Cube Root
        System.out.println("Cube Root :");
        System.out.println(Math.cbrt(9));

        //Exact Decrement
        System.out.println("Exact Decrement :");
        System.out.println(Math.decrementExact(7));

       
        //Exact Exponent Value
        System.out.println("Exponent value in Floating point Rep. :");
        System.out.println(Math.getExponent(12.3456));

       
        //Floor Division
        System.out.println("Round Division :");
        System.out.println(Math.floorDiv(50,9));

       
        System.out.println("Log base 10 :");
        System.out.println(Math.log10(100));

      
        System.out.println("Maximum :");
        System.out.println(Math.max(100,50));

      
        System.out.println("Tan :");
        System.out.println(Math.tan(45*Math.PI/180));



         System.out.print("Convert To Degree :");
        System.out.println(StrictMath.toDegrees(StrictMath.tanh(1)));

        
        
        System.out.print("Random :");
        System.out.println(Math.random()*1000);
        
        
        System.out.print("Power :");
        System.out.println(Math.pow(2, 3));
        
        
        System.out.print("Excact Product :");
        System.out.println(Math.multiplyExact(100, 200));
        
        
        System.out.print("Next Float Value :");
        System.out.println(Math.nextAfter(12.5, 11));
        
        
















        
    }
    
}
