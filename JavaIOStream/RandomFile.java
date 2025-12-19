import java.io.RandomAccessFile;

public class RandomFile {
    public static void main(String[] args) throws Exception{
        RandomAccessFile rf=new RandomAccessFile("D:\\javaABD\\JavaIOStream\\Data.txt", "rw");
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        rf.write('d');

         System.out.println((char)rf.read());

         rf.skipBytes(3);   //it will skip the 3 bytes

        System.out.println((char)rf.read());
         System.out.println(rf.getFilePointer());   //it will jump on E

         rf.seek(rf.getFilePointer()+2);  //it will move forward or backward directly in the position

    }
    
}
