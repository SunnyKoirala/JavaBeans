package javabeanwithserializable;
import java.io.Serializable;
public class SerializableExample implements Serializable{
    private int id;
    private String name;

    public SerializableExample() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
