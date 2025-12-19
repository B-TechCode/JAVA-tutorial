//Reperesentation of Two-Dimension Array
//For using Nested Loop

// public class TwoDimension {
//     public static void main(String[] args) {
//         int A[][] = {{1,2,3},{2,3,4},{5,6,7}};

//         for(int i=0; i<A.length; i++){
//             for(int j=0; j<A[0].length; j++){
//                 System.out.print(A[i][j]+" ");

//             }
//             System.out.println("");
//         }
//     }
    
// }

//By using foreach Loop

// public class TwoDimension{
//     public static void main(String[] args) {
//         int A[][] = {{1,2,3},{2,3,4},{5,6,7}};

//         for(int x[]:A){

//             for(int y:x){
//                 System.out.println(y);

//             }
          
//         }
        
//     }
// }

//Now Jagged Array

public class TwoDimension{
    public static void main(String[] args) {
       
        int A[][];
        A=new int[3][];

        A[0]=new int[5];
        A[1]=new int[3];
        A[2]=new int[8];

        for(int i=0; i<A.length; i++){
            for(int j=0; j<A[i].length;j++){
                System.out.print(A[i][j]+" ");

            }
            System.out.println("");
        }




    }
}


