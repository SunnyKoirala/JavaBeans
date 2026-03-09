package eventinbeans;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

public class Person implements Serializable {
    private String name;
    private PropertyChangeSupport support; // helps manage listeners

    public Person() {
        support = new PropertyChangeSupport(this);
    } // this creates a support object and add the support object to the person object created in the TestEvent class

    // Add listener
    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    } // this method belongs to PropertyChangeSupport class which is defined in the import java.beans.PropertyChangeSupport;

    // Remove listener
    public void removePropertyChangeListener(PropertyChangeListener pcl) {
        support.removePropertyChangeListener(pcl);
    } //it is used to remove the unused listener for proper utilization of resources and better clean code and memory leaks.

    // Setter with event firing
    public void setName(String name) {
        String oldName = this.name;
        this.name = name;
        // Notify listeners about the change
        support.firePropertyChange("name", oldName, name); //it fire the
    }

    public String getName() {
        return name;
    }
}
