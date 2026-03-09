package eventinbeans;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
public class NameListener implements PropertyChangeListener {
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        System.out.println("Name changed from " + evt.getOldValue() + " to " + evt.getNewValue());
    }
}
