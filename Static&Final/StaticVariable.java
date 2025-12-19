


//Explaning about Variable Member
class HondaCity{
    static long price=10;   //Static variable
    int a,b;                //Instance Variable


    static double OnRoadPrice(String city){
        switch(city.toLowerCase()){
            case "delhi":
                return price + price * 0.1;


            case "member":
            return price + price * 0.09;       

            default:
               return price;

            }
        }
    }

public class StaticVariable{
    public static void main(String[] args) {
        System.out.println(HondaCity.price);

        
    }
    
}



//Another Example of Static keyboard
// class Test{
//     static int x=10;
//     int y=20;

//     void show(){
//         System.out.println(x+" "+y);
//     }
//     //Method
//     static void display(){
//         System.out.println(x);
//     }

// }

// public class StaticVariable{
//     public static void main(String[] args) {
//         Test t1=new Test();
//         t1.show();

//         //Changing the vakue of x and Y:
//         t1.x=20;
//         t1.y=30;

//         Test t2=new Test();
//         t2.show();
//     }
// }