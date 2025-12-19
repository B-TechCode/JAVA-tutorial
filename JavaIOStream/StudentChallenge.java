import java.io.*;

public class StudentChallenge {
    public static void main(String[] args) {
        float list[] = {1.2f, 3.45f, 6.78f, 9.01f, 2.34f};

        try {
            // Writing to file
            FileOutputStream fos = new FileOutputStream("List.txt");
            DataOutputStream dos = new DataOutputStream(fos);

            dos.writeInt(list.length); // write the length first
            for (float f : list) {
                dos.writeFloat(f); // write each float
            }

            dos.close();
            fos.close();

            // Reading from file
            FileInputStream fis = new FileInputStream("List.txt");
            DataInputStream dis = new DataInputStream(fis);

            int length = dis.readInt(); // read the number of elements
            float data;
            for (int i = 0; i < length; i++) {
                data = dis.readFloat(); // read each float
                System.out.println(data);
            }

            dis.close();
            fis.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
