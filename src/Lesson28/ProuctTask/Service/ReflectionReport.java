package Lesson28.ProuctTask.Service;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionReport {
    public static void printReport(Class<?> clazz) {
        System.out.println("Class: " + clazz.getName());
        System.out.println("------------------------------------------------");

        Class<?> current = clazz;
        while (current != null && current != Object.class) {

            System.out.println("Fields of class: " + current.getSimpleName());
            Field[] fields = current.getDeclaredFields();
            for (Field field : fields) {

                System.out.print("Field: " + field.getName());
                System.out.print(", Type: " + field.getType().getSimpleName());

                // Проверяем аннотации
                Annotation[] annotations = field.getAnnotations();
                StringBuilder anns = new StringBuilder();
                for (Annotation ann : annotations) {
                    String name = ann.annotationType().getSimpleName();
                    if (name.equals("NotBlank") || name.equals("Range") || name.equals("SkuFormat")) {
                        if (anns.length() > 0) anns.append(", ");
                        anns.append(name);
                    }
                }
                if (anns.length() > 0) {
                    System.out.print(", Annotations: " + anns);
                }

                System.out.println();
            }

            System.out.println("\nMethods of class: " + current.getSimpleName());
            Method[] methods = current.getDeclaredMethods();
            for (Method method : methods) {
                System.out.println("Method: " + method.getName());
            }

            System.out.println("------------------------------------------------\n");

            current = current.getSuperclass(); // переходим к родителю (бонус)
        }
    }

}
