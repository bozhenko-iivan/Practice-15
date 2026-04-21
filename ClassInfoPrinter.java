package ua.university;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class ClassInfoPrinter {
    public static void print(Class<?> clazz) {
        System.out.println("Metadata for class " + clazz.getName());
        System.out.println("\nSuperclass: " + (clazz.getSuperclass() != null ? clazz.getSuperclass().getName() : "none"));
        System.out.println("\nInterfaces: " + Arrays.toString(Arrays.stream(clazz.getInterfaces()).map(Class::getName).toArray()));
        System.out.println("\nDeclared Fields:");
        for (Field f : clazz.getDeclaredFields()) {
            System.out.println(f.getType().getSimpleName() + " " + f.getName());
        }
        System.out.println("\nDeclared Methods:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println(m.getReturnType().getSimpleName() + " " + m.getName());
        }
        System.out.print("\n");
    }
}