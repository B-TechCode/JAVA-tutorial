

//Introduction of Generic 
// public class Intro {
//     public static void main(String[] args) {
//         Object obj[]=new Object[3];

//         String s[]=new String[3];

//         obj[0]="hi";
//         obj[1]="bye";
//         obj[2]=new Integer(10);


//         String str;
//         for(int i=0; i<3; i++){
//             str=(String)obj[i];
//             System.out.println(str);
//         }
        
//     }
// }

public class Intro<T>{
    T data[]=(T[]) new Object[3];
    public static void main(String[] args) {
        Intro<String> gd=new Intro();
        gd.data[0]="hi";
        gd.data[1]="bye";
        String str=gd.data[0];
        
    }
}