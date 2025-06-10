package com.example.ecommerce.check.utils;

import com.example.ecommerce.check.asm.LineNumberExtractorVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Optional;

public class AsmMethodUtils {
    public static Optional<Integer> getMethodLineNumber(Method targetMethod) {
        String className = targetMethod.getDeclaringClass().getName();
        String resourcePath = "/" + className.replace('.', '/') + ".class";

        try (InputStream classStream = targetMethod.getDeclaringClass().getResourceAsStream(resourcePath)) {
            if (classStream == null) return Optional.empty();

            ClassReader reader = new ClassReader(classStream);
            LineNumberExtractorVisitor visitor = new LineNumberExtractorVisitor(
                    targetMethod.getName(),
                    Type.getMethodDescriptor(targetMethod)
            );
            reader.accept(visitor, 0);
            return visitor.getLineNumber();

        } catch (IOException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
