package Mentor.Lesson12.Model;

import Mentor.Lesson12.NotNull;


import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class RegisterRequest {
    @NotNull
   public String username;

    @NotNull
   public String password;

    String bio;
    public static List<String> validate(Object obj) throws IllegalAccessException {

        List<String> errors = new ArrayList<>();

        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field field : fields) {

            if (field.isAnnotationPresent(NotNull.class)) {

                field.setAccessible(true);

                Object value = field.get(obj);

                if (value == null) {
                    errors.add(field.getName() + " must not be null");
                }
            }
        }

        return errors;
    }

}
