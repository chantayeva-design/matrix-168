package Lesson23;

public @interface PastOrPresent {
    String message() default "Date must be in the past or present";
}
