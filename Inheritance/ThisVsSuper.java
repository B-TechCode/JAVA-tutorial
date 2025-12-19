

// Explanation of This and super keyword

// i)This Keyword

//   properties
class Rectangle{
    int length;
    int breadth;


    Rectangle(int length, int breadth){
        this.length=length;    //this both line is calling properties  method
        this.breadth=breadth;
    }

    void display(){
        System.out.println("Length :"+this.length);
        System.out.println("Breadth :"+this.breadth);
    }
}
public class ThisVsSuper {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle(5,10);
        r1.display();
        
    }
    
}



