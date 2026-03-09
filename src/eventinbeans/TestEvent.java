package eventinbeans;
public class TestEvent {
    public static void main(String[] args) {
        Person person = new Person();
        NameListener listener = new NameListener();

        // Add listener to the person bean
        person.addPropertyChangeListener(listener);

        // Change the name (this triggers the event)
        person.setName("Sunny");
        person.setName("Koirala");
    }
}

