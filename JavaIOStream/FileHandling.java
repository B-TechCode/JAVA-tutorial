
import java.io.*;
// public class FileHandling{
//     public static void main(String[] args) throws Exception{
//         File f=new File("D:\\javaABD");

//         System.out.println(f.isDirectory());
//         String list[]=f.list();        //i got list of files

//         for(String x:list){
//             System.out.println(x);
            
//         }
        
//     }
// }



public class FileHandling{
    public static void main(String[] args) throws Exception{
        File f=new File("D:\\javaABD");

        System.out.println(f.isDirectory());
        File list[]=f.listFiles();        //i got list of files

        for(File x:list){
            System.out.print(x.getName()+" ");
            System.out.print(x.getName());
            
        }
        
    }
}
