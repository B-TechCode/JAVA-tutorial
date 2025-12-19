
// class Super{
//     public void display(){
//         System.out.println("Hello");
//     }
// }

// class Sub extends Super{

//     @Override
//     public void display(){
//         System.out.println("Hello Welcome");
//     }
// }
// public class MethodOveride {
//     public static void main(String[] args) {
//         // Super su=new Super();  //Go for your note and learn this logic(O/P is Hello)
//         // su.display();

//         Sub sb=new Sub();   //(O/P is Hello Welcome (why it is gave only hello welcome o/p, it extends the super class also then why it is not gave the o/p ==Hello:))
//         sb.display();        //(it is becz super class is hidden)

        
//     }
    
// }


//Another Example

class TV{
    public void switchON(){System.out.println("TV is Switched oN:");}
    public void changeChannel(){System.out.println("TV Channel is changed:");}
}

class SmartTV extends TV{
    @Override
    public void switchON(){System.out.println("TV is Switched oN:");}
    @Override
    public void changeChannel(){System.out.println("TV Channel is changed:");}

    public void browse(){System.out.println("Smart TV is Browsing");}

}
public class MethodOveride{
    public static void main(String[] args) {
        TV t=new TV();
        t.switchON();
        t.changeChannel();
        
        SmartTV st=new SmartTV();
        st.switchON();
        st.changeChannel();
        st.browse();
    }
}