

//Explaning About FileInputStream and FileReader

//We can read the data from a FileInputStream.
import java.io.*;

// public class MyFileReader {
//     public static void main(String[] args) throws Exception  {
//         try(FileInputStream fis = new FileInputStream("D:\\javaABD\\JavaIOStream\\Example.txt")){

//             byte b[]=new byte[fis.available()];  //Object is created
            
//             fis.read(b);  //It will read the All bytes from a file & store in array

//             String str=new String(b);   //Convert byte array to String
//             System.out.println(str);
//         }   
//     } 
// }

//Explanation Byte To Byte

public class MyFileReader {
    public static void main(String[] args) throws Exception  {
        try(FileInputStream fis = new FileInputStream("D:\\javaABD\\JavaIOStream\\Example.txt")){

           int x;

           do{
               x=fis.read();
               if(x!=-1)
                   System.out.print((char)x);

           }while(x!=-1);
        }   
    } 
}
