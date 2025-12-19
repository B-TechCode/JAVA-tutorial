
import java.io.*;



//How to copy a file

public class SCIO1 {
    public static void main(String[] args) throws Exception {
        FileInputStream fis=new FileInputStream("Source1.txt"); //File opening called Sourc.txt

        FileOutputStream fos=new FileOutputStream("Source2.txt"); //Opening a file called Source.txt

        int b;
        while((b=fis.read())!=-1){
            if(b>=65 && b<=90)fos.write(b+32);

            else fos.write(b);

        }

        fis.close();
        fos.close();

    }
    
}
