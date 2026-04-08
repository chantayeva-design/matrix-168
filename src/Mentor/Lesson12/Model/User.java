package Mentor.Lesson12.Model;

import Mentor.Lesson12.JsonField;

import java.lang.reflect.Field;

public class User {
    @JsonField("user_name")
    private String name;

    @JsonField
    private int age;

    private String password;

    public User(String name, int i) {
        this.age=i;
        this.name=name;
    }


    public static String toJson(Object obj){
        String result = "{";

        //  Bütün field-ləri götürürük
        Field[] fields = obj.getClass().getDeclaredFields();

        for (Field field : fields) {

            // Yalnız @JsonField olanlar
            if (field.isAnnotationPresent(JsonField.class)) {

                field.setAccessible(true); // private üçün

                try {
                    //  Annotation-u götürürük
                    JsonField annotation = field.getAnnotation(JsonField.class);

                    // Key seçirik
                    String key;
                    if (annotation.value().isEmpty()) {
                        key = field.getName();
                    } else {
                        key = annotation.value();
                    }

                    // Dəyəri götürürük
                    Object value = field.get(obj);

                    //  JSON-a əlavə edirik
                    result += "\"" + key + "\":";

                    if (value instanceof String) {
                        result += "\"" + value + "\"";
                    } else {
                        result += value;
                    }

                    result += ",";
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        //  Sondakı artıq vergülü silirik
        if (result.endsWith(",")) {
            result = result.substring(0, result.length() - 1);
        }

        result += "}";

        return result;
    }

}
