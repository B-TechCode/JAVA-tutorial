

public class OneDimensionArray {
    public static void main(String[] args) {
        int A[]={1,2,3,4,5};

        A[2]=15;
        for(int i=0; i<A.length; i++){
            System.out.println(A[i]++);
        }   
    }   
}
