package BeanInfoInterface;

public class Student {
    private String name;
    private int age;
    private String secretCode; // we want to HIDE this

    public Student() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getSecretCode() { return secretCode; }
    public void setSecretCode(String secretCode) { this.secretCode = secretCode; }


}

