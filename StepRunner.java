package ua.university;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StepRunner {
    public static void run(Object target) {
        Class<?> clazz = target.getClass();
        List<Method> stepMethods = new ArrayList<>();
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Step.class)) {
                stepMethods.add(method);
            }
        }
//        stepMethods.sort(Comparator.comparingInt(m -> m.getAnnotation(Step.class).order()));
        stepMethods.sort((m1, m2) -> m1.getAnnotation(Step.class).order() - m2.getAnnotation(Step.class).order());
        for (Method method : stepMethods) {
            if (method.getReturnType() != void.class || method.getParameterCount() != 0) {
                throw new StepValidationException("Method " + method.getName() + " should have void and no params");
            }
            try {
                method.setAccessible(true);
                method.invoke(target);
            } catch (IllegalAccessException e) {
                throw new StepValidationException("Inaccessible method" + method.getName(), e);
            } catch (InvocationTargetException e) {
                throw new StepValidationException("Error handling method " + method.getName(), e.getCause());
            }
        }
    }
}