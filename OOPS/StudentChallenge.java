


//How to find Cylinder  properties by using Constructor

class Cylinder{
    private double radius;
    private double height;

//Default Constructor
    public Cylinder(){
        radius =1;     //Default Radius
        height=1;      //Default height
    }


    //parameterised Constructor
    public Cylinder(double r, double h){
        radius=r;
        height=h;
    }

    // Method to calculate Lid Area (Top/Bottom Circle)
    public double lidArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate Total Surface Area
    public double totalSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    // Method to calculate Volume
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    public void display(){
        System.out.println("Radius: " + radius);
        System.out.println("Height: " + height);
        System.out.println("Lid Area: " + lidArea());
        System.out.println("Total Surface Area: " + totalSurfaceArea());
        System.out.println("Volume: " + volume());
    }


}
public class StudentChallenge {
    public static void main(String[] args) {
        Cylinder c1=new Cylinder();
        System.out.println("Cylinder 1(Default Constructor):");
        c1.display();

        Cylinder c2=new Cylinder(7,10);
        System.out.println("\nCylinder 2 (parameterized Constructor):");
        c2.display();
        
    }
    
}
