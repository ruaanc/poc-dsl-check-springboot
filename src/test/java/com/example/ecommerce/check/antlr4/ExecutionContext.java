package com.example.ecommerce.check.antlr4;

import com.example.ecommerce.check.utils.AsmMethodUtils;

import java.lang.reflect.Method;

public class ExecutionContext {
    String methodName;
    String methodPath;
    Class<?> methodClass;
    Object instance;

    public ExecutionContext(Method method, Object instance) {
        methodClass = method.getDeclaringClass();
        methodName = method.getName();
        AsmMethodUtils.getMethodLineNumber(method).ifPresent(line -> methodPath = String.format(
                "%s.%s(%s.java:%s)", methodClass.getName(), method.getName(), methodClass.getSimpleName(), line));
        this.instance = instance;
    }
}
