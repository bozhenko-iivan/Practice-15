package ua.university;

public class ServiceFactory {
    public static Object create(String className) throws RuntimeException {
        try {
            Class<?> clazz = Class.forName(className);
            return clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Error creating service: " + className, e);
        }
    }
}