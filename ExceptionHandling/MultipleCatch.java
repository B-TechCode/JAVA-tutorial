
//Muitiple Catch As Well as Nested Catch

public class MultipleCatch {
    public static void main(String[] args) {

        try {
            int A[] ={30,20,10,40,0};

            int c=A[0]/A[4];
            System.out.println("Division is "+c);
            System.out.println(A[3]);
        } catch (ArithmeticException e) {
            System.out.println("Denominator should not be 0");


        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index is Invalid");
        }

        System.out.println("Bye");
        

        
    }
    
}
