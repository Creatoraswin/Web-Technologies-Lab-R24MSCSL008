import java.beans.*;
public class Main {
    public static void main(String[] args) throws IntrospectionException {
        BeanInfo info = Introspector.getBeanInfo(StudentBean.class, Object.class);
        for (PropertyDescriptor p : info.getPropertyDescriptors()) {
            System.out.println(p.getName() + " : " + p.getPropertyType().getSimpleName());
            System.out.println("  Getter: " + p.getReadMethod().getName() + ", Setter: " + p.getWriteMethod().getName());
        }
        for (MethodDescriptor m : info.getMethodDescriptors()) System.out.println("Method: " + m.getMethod().getName());
    }
}
