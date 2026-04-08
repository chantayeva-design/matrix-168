package Lesson28.ProuctTask.Service;

import Lesson23.Annotationlar.NotBlank;
import Lesson23.Annotationlar.Range;
import Lesson23.Annotationlar.SkuFormat;
import Lesson23.Exception.ValidationException;

import java.lang.reflect.Field;

public class Validator {


    public static<T> void validate(T obj) throws ValidationException {
        String[] errors = new String[100];
        int count = 0;

        Class<?> clazz = obj.getClass();

        while (clazz != null && clazz != Object.class) {

            for (Field field : clazz.getDeclaredFields()) {

                field.setAccessible(true);

                try {
                    Object value = field.get(obj);


                    // 1) @NotBlank

                    if (field.isAnnotationPresent(NotBlank.class)) {

                        if (field.getType() != String.class ||
                                value == null ||
                                ((String) value).trim().isEmpty()) {

                            errors[count++] =
                                    field.getName() + " cannot be blank";
                        }
                    }


                    // 2) @Range

                    if (field.isAnnotationPresent(Range.class)) {

                        Range range = field.getAnnotation(Range.class);

                        if (value == null) {
                            errors[count++] = field.getName() + " cannot be null";
                        } else if (value instanceof Number) {

                            double number = ((Number) value).doubleValue();

                            if (number < range.min() || number > range.max()) {
                                errors[count++] =
                                        field.getName() + " must be between "
                                                + range.min() + " and " + range.max();
                            }

                        } else {
                            errors[count++] =
                                    field.getName() + " must be numeric";
                        }
                    }


                    // 3) @SkuFormat

                    if (field.isAnnotationPresent(SkuFormat.class)) {

                        if (field.getType() != String.class ||
                                value == null ||
                                !((String) value).matches("^PRD-\\d+$")) {

                            errors[count++] =
                                    field.getName() + " must match ^PRD-\\d+$";
                        }
                    }

                } catch (IllegalAccessException e) {
                    errors[count++] = "Cannot access " + field.getName();
                }
            }

            clazz = clazz.getSuperclass();
        }


        if (count > 0) {

            String message = "";
            for (int i = 0; i < count; i++) {
                message += errors[i] + "\n";
            }

            throw new ValidationException(message);
        }

    }

//    public static <T> void validate (T item) throws ValidationException {
//        if (item == null) {
//            throw new ValidationException("Item cannot be null");
//        }
//    }

    public static <T > void validateAll (T[]items) throws ValidationException {

        if (items == null) {
            throw new ValidationException("Array cannot be null");
        }

        for (T item : items) {
            Validator.validate(item);
        }
    }
}

//Bu method reflection istifadə edib:
//- obj.getClass() və super class-lara qədər (Product-a qədər) bütün field-ləri gəzir
//- field.setAccessible(true) edib dəyəri oxuyur
//- aşağıdakı qaydalarla yoxlayır:
//
//3.1) @NotBlank:
//- field type String olmalıdır
//- value == null və ya value.trim().isEmpty() olarsa -> error
//
//3.2) @Range:
//- field type: int, long, double (və wrapper-lar) ola bilər
//- numeric value min/max aralığında olmalıdır (inclusive)
//- uyğun deyilsə -> error
//
//3.3) @SkuFormat:
//- String sku pattern: ^PRD-\d+$
//- uyğun deyilsə -> error
//
//Əgər 1 və ya daha çox error varsa:
//- throw new ValidationException(listOfErrorsAsText)


