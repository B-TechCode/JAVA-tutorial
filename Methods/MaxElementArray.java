
//Find Max Element in an Array

public class MaxElementArray {

    static int max(int A[]){
        int maxElement = A[0];  //Asume first element is max
        for(int i=1; i<A.length; i++){
            if(A[i]> maxElement){
                maxElement = A[i]; //update max if a big element is found
            }
        }
        return maxElement;
        
    }

    public static void main(String[] args) {
        int A[] = {2,3,4,7,5,8};
        System.out.println(max(A));
        
    }
    
}
