

//parent class
class Circle{
    public double radius;

    public double area(){                  //PIr*r
        return Math.PI*radius*radius;
    }

    public double perimeter(){        //per=2PIr
        return 2*Math.PI*radius;
    }

    public double circumference(){
        return perimeter();
    }
}


//child class OR Sub class
class Cylinder extends Circle{
    public double height;
    public double volume(){         //vol=area*height
        return area()*height;
    }
}
public class Inherit {
    public static void main(String[] args) {
       
        Cylinder c2= new Cylinder();
        c2.radius=7;
        c2.height=10;
        System.out.println("volume "+c2.volume());
        System.out.println("Area "+c2.area());
        
    }
    
}
