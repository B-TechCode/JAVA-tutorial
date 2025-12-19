public class CopyingArray {
    public static void main(String[] args) {
        int[] A={8,6,10,9,2,15,7,13,14,11};
        int[] B=new int[10];

        for(int i=0; i<A.length; i++){
            System.out.print(A[i] + ",");

        }
        System.out.println("\n");

        //Copy element from A TO B

        for(int i=0; i<A.length; i++){
            B[i]=A[i];
        }
        
        for(int i=0; i<B.length; i++){
            System.out.print(B[i] + ",");
        }
        System.out.println();
        
    }
}
 
//Reverse Copying Array

// public class CopyingArray{
//  public static void main(String[] args){

//     int A[]={8,6,10,9,2,15,7,13,14,11};
//     int B[]=new int[10];
    
//     for(int i=A.length-1,j=0;i>=0;i--,j++)
//     {
//         B[j]=A[i];
//     }
    
//     for(int x:B)
//     {
//         System.out.print(x+",");
//     }
//     System.out.println();
//  }

// }


//Increasing Size of Array

// public class CopyingArray{
//     public static void main(String[] args) {
//         int A[] ={8,6,10,9,2};
//         int B[] = new int[2*A.length];


//         // Print original array A

//         for(int i=0; i<A.length; i++){
//             System.out.print(A[i] + ",");

//         }
//         System.out.println();
//         //Copying A To B

//         for(int i=0; i<A.length; i++){
//             B[i]=A[i];
            
//         }

//         // Print new array B
//         for(int i=0;i<B.length; i++){
//             System.out.print(B[i] + ",");
//         }
//         System.out.println();
//     }
// }