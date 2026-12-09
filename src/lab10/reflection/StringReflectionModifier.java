package lab10.reflection;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;

public class StringReflectionModifier {

    public static void mutateString(String target, String replacement) throws ReflectiveOperationException {
        if (target == null || replacement == null) {
            throw new IllegalArgumentException("Рядки не можуть бути null.");
        }

        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);
        Object internalValue = valueField.get(target);

        if (internalValue instanceof byte[] byteArray) {
            // Java 9+ (Compact Strings: Latin1 або UTF-16LE)
            Field coderField = String.class.getDeclaredField("coder");
            coderField.setAccessible(true);

            byte replacementCoder = coderField.getByte(replacement);
            byte[] replacementBytes = (byte[]) valueField.get(replacement);

            coderField.setByte(target, replacementCoder);
            valueField.set(target, replacementBytes.clone());
        } else if (internalValue instanceof char[] charArray) {
            // Java 8 (масив char[])
            char[] replacementChars = replacement.toCharArray();
            if (charArray.length >= replacementChars.length) {
                System.arraycopy(replacementChars, 0, charArray, 0, replacementChars.length);
                for (int i = replacementChars.length; i < charArray.length; i++) {
                    charArray[i] = '\0';
                }
            } else {
                valueField.set(target, replacementChars);
            }
        }
    }
}