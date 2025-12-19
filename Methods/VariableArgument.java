
//Example 1: Varargs with Integer Arguments
// public class VariableArgument {
  
//     // A method that takes variable
//     // number of integer arguments.
//     static void fun(int... a)
//     {
//         System.out.println("Number of arguments: "
//                            + a.length);

//         // using for each loop to display contents of a
//         for (int i : a)
//             System.out.print(i + " ");
//         System.out.println();
//     }

//     // Driver code
//     public static void main(String args[])
//     {
//         // Calling the varargs method with
//         // one parameter
//         fun(100);

//         // four parameters
//         fun(1, 2, 3, 4);

//         // no parameter
//         fun();
//     }
// }


//Practising variable Argument problem(For Int)

// public class VariableArgument{
//     static void show(int ...A){
//         for(int x:A){
//             System.out.println(x);
//         }
//     }
//     public static void main(String[] args) {
//         show(); //It will not give any o/p
//         show(10,20,30);//It will give o/p

//         //This is Anonymous Array, whic does not have any Reference.
//         show(new int[]{3,5,7,9,11,13,15}); //It goes in heap becz new keyword is here 
        
//     }
// }

//For String

// public class VariableArgument{
//     static void showList(String ...S){
//         for(int i=0;i<S.length; i++){
//             System.out.println(i+1+". "+S[i]);
//         }
//     }
//     public static void main(String[] args) {
//         showList("Aakash", "Rashim", "Ankit", "Bivek");
        
//     }
// }



//Maximum of number using varagrs

public class VariableArgument{
    static int max(int ...A){
        if(A.length==0)return Integer.MIN_VALUE;
        int max=A[0];
        for(int i=1; i<A.length; i++){
            if(A[i]>max){
                max=A[i];
            }
        }
        return max;

    }
    public static void main(String[] args) {
        System.out.println("Max of 10, 20, 30: " + max(10, 20, 30));
        System.out.println("Max of 5, 15, 25, 35, 45: " + max(5, 15, 25, 35, 45));
        System.out.println("Max of -1, -2, -3, -4: " + max(-1, -2, -3, -4));
        System.out.println("Max of no numbers: " + max()); // Should return Integer.MIN_VALUE
        
        
    }
}


