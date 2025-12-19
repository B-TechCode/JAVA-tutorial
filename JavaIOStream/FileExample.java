

import java.io.*;

public class FileExample {
    public static void main(String[] args) {
        try {
            // Writing to a file using FileOutputStream
            FileOutputStream fout = new FileOutputStream("example.txt");
            String data = "Hello, Core Java!";
            fout.write(data.getBytes()); // Writing byte data
            fout.close();
            System.out.println("Data written to file.");

            // Reading from a file using FileInputStream
            FileInputStream fin = new FileInputStream("example.txt");
            int i;
            while ((i = fin.read()) != -1) {
                System.out.print((char) i);
            }
            fin.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
