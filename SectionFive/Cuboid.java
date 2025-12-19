//Find the cuboid 
import java.util.Scanner;
public class Cuboid {
    public static void main(String[] args) {
        int length,height,breadth;
        int totalArea,volume;
        System.out.println("Enter a length, breadth and height");
        Scanner sc=new Scanner(System.in);
        length=sc.nextInt();
        breadth=sc.nextInt();
        height=sc.nextInt();

        //Find the total area and Volume
        totalArea=2*(length*breadth+length*height+breadth*height);
        volume=length*breadth*height;

        System.out.println("totalArea "+totalArea);
        System.out.println("volume "+volume);
      
    }   
}
