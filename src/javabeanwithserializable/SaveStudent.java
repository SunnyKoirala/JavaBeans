package javabeanwithserializable;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
public class SaveStudent {
    public static void main(String[] args) {

        try {
            SerializableExample s = new SerializableExample();
            s.setId(101);
            s.setName("Sunny");

            FileOutputStream fos = new FileOutputStream("student.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s);

            oos.close();
            fos.close();

            System.out.println("Object saved successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
