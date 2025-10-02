package annotation;

import java.lang.reflect.Field;

import error.BlankException;

public class ValidationUtil {
    public static void validationReflection(Object object)
            throws IllegalArgumentException {
        Field[] fields = object.getClass().getDeclaredFields();
        for (Field field : fields) {
            // Cek apakah field memiliki annotation NotBlank
            if (field.getAnnotation(NotBlank.class) != null) {
                // Memaksa supaya field bisa diakses walaupun private
                field.setAccessible(true);
                try {
                    String value = (String) field.get(object);
                    if (value == null || value.isBlank())
                        throw new BlankException("Field " + field.getName() + " is blank");
                } catch (IllegalAccessException e) {
                    throw new IllegalArgumentException(e.getMessage());
                }
            }
        }
    }
}
