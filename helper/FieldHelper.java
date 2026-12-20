
package neptune.helper;

import java.lang.reflect.Field;

public class FieldHelper
{
    public final Field field;
    
    public FieldHelper(final Class class1, final String string) {
        this.field = ReflectFields.getField(class1, string);
        if (this.field == null) {
            System.out.println("Field Not Found; " + class1.getName() + " - " + string);
        }
    }
    
    public Object get(final Object object) {
        try {
            return this.field.get(object);
        }
        catch (IllegalArgumentException | IllegalAccessException ex) {
            return null;
        }
    }
    
    public Object getStatic() {
        try {
            return this.field.get(null);
        }
        catch (IllegalArgumentException | IllegalAccessException ex) {
            return null;
        }
    }
    
    public void set(final Object object1, final Object object2) {
        try {
            this.field.set(object1, object2);
        }
        catch (IllegalArgumentException ex) {}
        catch (IllegalAccessException ex2) {}
    }
    
    public void setStatic(final Object object) {
        try {
            this.field.set(null, object);
        }
        catch (IllegalArgumentException ex) {}
        catch (IllegalAccessException ex2) {}
    }
    
    @Override
    public String toString() {
        return this.field.toString();
    }
}
