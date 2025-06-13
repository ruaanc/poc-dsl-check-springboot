package com.example.ecommerce.check;

import com.example.ecommerce.annotation.Check;
import com.example.ecommerce.check.utils.JsonUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

class CheckTest {

    @Test
    void testExecute() {

        Set<Method> allMethods = TestHelper.getMethodsForTesting();

        for (Method method : allMethods) {
            Check[] checks = method.getAnnotationsByType(Check.class);
            Arrays.stream(checks).forEach(check -> {
                try {
                    String[] args = check.args();

                    Object[] parsedArgs = TestHelper.parseArguments(args, method.getParameterTypes());

                    Object instance = TestHelper.getMethodClass(method);
                    Map<String, Object> mock = new HashMap<>();
                    if(!check.mockValues().equals("{}")) {
                        mock = JsonUtil.readJsonString(check.mockValues());
                    }
                    TestHelper.methodExecute(instance, method, check, parsedArgs, mock);
                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

}
