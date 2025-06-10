package com.example.ecommerce.check;

import com.example.ecommerce.annotation.Check;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Set;

class CheckTest {

    @Test
    void testExecute() {

        Set<Method> allMethods = TestHelper.getMethodsForTesting();

        for (Method method : allMethods) {
            Check[] checks = method.getAnnotationsByType(Check.class);
            Arrays.stream(checks).forEach(check -> {
                String[] args = check.args();

                Object[] parsedArgs = TestHelper.parseArguments(args, method.getParameterTypes());

                Object instance = TestHelper.getMethodClass(method);
                TestHelper.methodExecute(instance, method, check, parsedArgs);
            });
        }
    }

}
