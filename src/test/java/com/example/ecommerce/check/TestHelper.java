package com.example.ecommerce.check;

import com.example.ecommerce.EcommerceApplication;
import com.example.ecommerce.annotation.Check;
import com.example.ecommerce.annotation.Checks;
import com.example.ecommerce.check.antlr4.DSLRunner;
import com.example.ecommerce.check.utils.ConverterUtil;
import com.example.ecommerce.check.utils.JsonUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mockito.Mockito;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;

public class TestHelper {

    private static final Logger logger = LogManager.getLogger(TestHelper.class);

    public static void methodExecute(Method method, Check check, Object[] parsedArgs, Map<String,
            Object> mock) throws IllegalAccessException, NoSuchFieldException {

        Class<?> clazz = method.getDeclaringClass();

        Object classInstance = mockValues(mock, clazz);

        try {
            if(method.getReturnType().equals(Void.TYPE)) {
                method.invoke(classInstance, parsedArgs);
                DSLRunner.execute(check.validation(), method, classInstance);
            } else {
                Object methodResponse = ConverterUtil.convertNonNumberToQuotedString(method.invoke(classInstance, parsedArgs));
                DSLRunner.execute(
                        String.format(check.validation(), JsonUtil.isJsonString(methodResponse)
                                ? JsonUtil.wrapWithSingleQuotes(String.valueOf(methodResponse)) : methodResponse),
                        method,
                        classInstance);
            }
        } catch (IllegalAccessException | InvocationTargetException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private static Object mockValues(Map<String, Object> mock, Class<?> clazz)
            throws NoSuchFieldException, IllegalAccessException {
        Object classInstance = createInstance(clazz);
        for (Map.Entry<String, Object> entry : mock.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Field field = clazz.getDeclaredField(key);
            field.setAccessible(true);
            field.set(classInstance, ConverterUtil.convert(field.getType(), value));
        }
        return classInstance ;
    }

    public static Object[] parseArguments(String[] args, Class<?>[] paramterTypes) {
        if(args.length != paramterTypes.length) {
            throw new IllegalArgumentException("The number of arguments cannot be greater than the number of parameter types.");
        }

        Object[] convertedArgs = new Object[paramterTypes.length];

        for (int i = 0; i < paramterTypes.length; i++) {
            convertedArgs[i] = ConverterUtil.convert(paramterTypes[i], args[i]);
        }

        return convertedArgs;
    }

    public static Set<Method> getMethodsForTesting() {

        Class<?> mainClass = EcommerceApplication.class;

        Reflections reflections = new Reflections(mainClass.getPackageName(), Scanners.MethodsAnnotated);

        Set<Method> methodWithCheck = reflections.getMethodsAnnotatedWith(Check.class);
        Set<Method> methodWithChecks = reflections.getMethodsAnnotatedWith(Checks.class);

        Set<Method> allMethods = new java.util.HashSet<>();
        allMethods.addAll(methodWithCheck);
        allMethods.addAll(methodWithChecks);
        return allMethods;
    }

    public static Object createInstance(Class<?> clazz) {
        try {

            Constructor<?> noArgConstructor = null;
            for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
                if (ctor.getParameterCount() == 0) {
                    ctor.setAccessible(true);
                    noArgConstructor = ctor;
                    break;
                }
            }

            if (noArgConstructor != null) {
                noArgConstructor.setAccessible(true);
                return noArgConstructor.newInstance();
            }

            for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
                ctor.setAccessible(true);
                Class<?>[] paramTypes = ctor.getParameterTypes();

                Object[] args = new Object[paramTypes.length];
                for (int i = 0; i < paramTypes.length; i++) {
                    args[i] = getDefaultValue(paramTypes[i]);
                }

                return ctor.newInstance(args);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating: " + clazz.getName(), e);
        }

        return null;
    }

    private static Object getDefaultValue(Class<?> type) {
        if (type == String.class) return "";
        if (type == int.class || type == Integer.class) return 0;
        if (type == boolean.class || type == Boolean.class) return false;
        if (type == double.class || type == Double.class) return 0.0;
        if (type == float.class || type == Float.class) return 0.0f;
        if (type == long.class || type == Long.class) return 1L;
        if (type == short.class || type == Short.class) return (short) 0;
        if (type == byte.class || type == Byte.class) return (byte) 0;
        if (type == char.class || type == Character.class) return '\0';

        try {
            return Mockito.mock(type);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return null;
    }

}
