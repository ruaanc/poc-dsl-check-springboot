package com.example.ecommerce.check;

import com.example.ecommerce.annotation.Check;
import com.example.ecommerce.check.utils.JsonUtil;
import com.example.ecommerce.utils.CpfUtil;
import com.example.ecommerce.utils.PriceUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class CheckTest {

    @TestFactory
    Stream<DynamicTest> dynamicCheckTests() {
        String mask = PriceUtil.maskPrice(new BigDecimal("9.00"));
        Set<Method> allMethods = TestHelper.getMethodsForTesting();

        return allMethods.stream()
                .flatMap(method -> {
                    Check[] checks = method.getAnnotationsByType(Check.class);
                    return Arrays.stream(checks).map(check -> {
                        String displayName = String.format(
                                "Test: %s(%s)", method.getName(),
                                String.join(", ", check.args()));
                        return dynamicTest(displayName, () -> {
                            try {
                                String[] args = check.args();
                                Object[] parsedArgs = TestHelper.parseArguments(args,
                                        method.getParameterTypes());

                                Map<String, Object> mock = new HashMap<>();
                                if (!check.mockValues().equals("{}")) {
                                    mock = JsonUtil.readJsonString(check.mockValues());
                                }

                                TestHelper.methodExecute(method, check,
                                        parsedArgs, mock);
                            } catch (JsonProcessingException | NoSuchFieldException
                                     | IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        });
                    });
                });
    }

}
