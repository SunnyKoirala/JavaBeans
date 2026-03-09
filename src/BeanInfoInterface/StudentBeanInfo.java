package BeanInfoInterface;
import java.beans.*;
public class StudentBeanInfo extends SimpleBeanInfo{
    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            // Show only name and age
            PropertyDescriptor nameProp =
                    new PropertyDescriptor("name", Student.class);
            nameProp.setShortDescription("Name of the student");

            PropertyDescriptor ageProp =
                    new PropertyDescriptor("age", Student.class);
            ageProp.setShortDescription("Age of the student");

            // We will NOT include secretCode → hidden

            return new PropertyDescriptor[] { nameProp, ageProp };

        } catch (Exception e) {
            return null;
        }
    }
}

