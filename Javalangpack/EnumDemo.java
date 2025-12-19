

// enum Dept{
//     CS, IT, CIVIL, ECE
// }
// public class EnumDemo {
//     public static void main(String[] args) {
//         Dept d=Dept.CS;
//         System.out.println(d.ordinal());  //it return the index(position)
//         System.out.println(Dept.valueOf("IT")); 

//         //List will give all the array value and stored in array
//         Dept list[]=Dept.values();
//         for(Dept x:list)
//         System.out.println(x);

        
//     }
    
// }

//Enum is aslo Used in Switch case:

// enum Dept{
//     CS, IT, CIVIL, ECE
// }
// public class EnumDemo {
//     public static void main(String[] args) {
//         Dept d=Dept.CS;
        
//         switch(d){
//             case CS: System.out.println("Head: john \nBlock: A");
//                    break;

//              case IT: System.out.println("Head: Smith \nBlock: A");
//                    break; 
                   
                   
//              case CIVIL: System.out.println("Head: Srinivas \nBlock: A");
//                    break;       
//         }
        
//     }
// }


//Enum has also used in constructor

 enum Dept{
    CS, IT, CIVIL, ECE;

    private Dept(){
        System.out.println(this.name());
    }

    public void display(){
        System.out.println(this.name()+ "+this.ordinal");
    }
}
public class EnumDemo {
    public static void main(String[] args) {
        Dept d=Dept.CS;
        d.display();
              
    }

}   
