

//Explanation about Buffered Stream AND Buffered Reader

//1) BufferedInput Stream 

import java.io.*;
// public class BufferedDemo {
//     public static void main(String[] args) throws Exception {
//         FileInputStream fis=new FileInputStream("D:\\javaABD\\JavaIOStream\\Test.txt");
//         BufferedInputStream bis=new BufferedInputStream(fis);

//         // System.out.println("File "+fis.markSupported());
//         // System.out.println("Buffer "+bis.markSupported());

//         System.out.print((char)bis.read());
//         System.out.print((char)bis.read());
//         System.out.print((char)bis.read());

//         bis.mark(10); //Read limit

//         System.out.print((char)bis.read());
//         System.out.print((char)bis.read());

//         bis.reset();

//         System.out.print((char)bis.read());
//         System.out.print((char)bis.read());

//     }    
// }


// 2) BufferedReader Stream 


public class BufferedDemo {
    public static void main(String[] args) throws Exception {
        FileReader fis=new FileReader("D:\\javaABD\\JavaIOStream\\Test.txt");
        BufferedReader bis=new BufferedReader(fis);

        // System.out.println("File "+fis.markSupported());
        // System.out.println("Buffer "+bis.markSupported());

        System.out.print((char)bis.read());
        System.out.print((char)bis.read());
        System.out.print((char)bis.read());

        bis.mark(10); //Read limit

        System.out.print((char)bis.read());
        System.out.print((char)bis.read());
  
        bis.reset();

        System.out.print((char)bis.read());
        System.out.print((char)bis.read());

    }    
}