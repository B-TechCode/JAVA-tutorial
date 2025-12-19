

//Explanation About ByteArray InputStream and ByteArray OutputStream

// 1)ByteArray InputStream
import java.io.*;
// public class ByteDemo {
//     public static void main(String[] args) throws Exception {
//         byte b[]={'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};

//         ByteArrayInputStream bis=new ByteArrayInputStream(b);

//         int x;
//         while((x=bis.read())!=-1){   //-1 shows the End of Stream.
//             System.out.println((char)x);
//         }
//         bis.close();       
//     }
    
// }

//2)ByteArray OutputStream

public class ByteDemo {
    public static void main(String[] args) throws Exception {
       

        ByteArrayOutputStream bos=new ByteArrayOutputStream(20);

        bos.write('a');
        bos.write('b');
        bos.write('c');
        bos.write('d');

        byte b[]=bos.toByteArray();  //Method

        for(byte x:b)
           System.out.println(x);

           //if i will change in char it will give a,b,c,d

           bos.close();      
               
    }
    
}