
package neptune.helper;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.lang.reflect.Method;

public class MethodHelper {
    public final Method method;

    public MethodHelper(final Class class1, final String string2, final String string3, final String string4) {
        this.method = this.getMethod(class1, string2, string3, string4);
    }

    public MethodHelper(final Class class1, final String string2, final String string3) {
        this(class1, string2, "", string3);
    }

    public Method getMethod(final Class class1, final String string2, final String string3, final String string4) {
        Method[] declaredMethods;
        for (int length = (declaredMethods = class1.getDeclaredMethods()).length, i = 0; i < length; ++i) {
            final Method method = declaredMethods[i];
            if (method.getName().equals(string2)) {
                String anObject = "";
                final Parameter[] parameters = method.getParameters();
                for (int j = 0; j < parameters.length; ++j) {
                    anObject = String.valueOf(anObject) + parameters[j].getType().getSimpleName();
                    if (j < parameters.length - 1) {
                        anObject = String.valueOf(anObject) + ",";
                    }
                }
                if (string3.equals(anObject) && method.getReturnType().getSimpleName().equals(string4)) {
                    return method;
                }
            }
        }
        System.out.println("Method not found; " + class1.getName() + "\n\t" + string4 + " " + string2 + "(" + string3 + ");");
        return null;
    }

    public Object get(final Object object, final Object... arr) {
        try {
            return this.method.invoke(object, arr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            return null;
        }
    }

    public Object get(final Object... arr) {
        try {
            return this.method.invoke(null, arr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            return null;
        }
    }

    @Override
    public String toString() {
        return this.method.toString();
    }
}
