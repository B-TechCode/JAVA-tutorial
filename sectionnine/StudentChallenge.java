//Adding Two Matrices

public class StudentChallenge {
    public static void main(String[] args) {
        int A[][] ={{3,5,9},{7,6,2},{4,3,5}};
        int B[][] ={{1,5,2},{6,8,4},{3,9,7}};
        int C[][]=new int[3][3];

        for(int i=0; i<A.length; i++){
            for(int j=0; j<A[i].length; j++){
                C[i][j] = A[i][j] + B[i][j];
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
        
    }  
}

//Multiplying 2 Matrices

// public class StudentChallenge{
//     public static void main(String[] args) {
//         int A[][] = {{3,5,9},{7,6,2},{4,3,5}};
//         int B[][] = {{1,0,0},{0,1,0},{0,0,1}};
//         int C[][]=new int[3][3];

//         for(int i=0; i<A.length; i++){
//             for(int j=0; j<A[i].length; j++){
//                 for(int k=0; k<A[j].length; k++){
//                     C[i][j] =A[i][k]*B[k][j];

//                     System.out.print(C[i][j]+" ");
//                 }
//                 System.out.println("");
//             }
//         }
//     }
// }


//How to Sorting Array in String(Sort in Alphabetically)

// public class StudentChallenge{
//     public static void main(String[] args) {
//         String arr[]={"java","python","pascal","smallest", "ada","basic"};
//         java.util.Arrays.sort(arr);
//         for(String x:arr)
//         System.out.println(x);    

//     }
// }
