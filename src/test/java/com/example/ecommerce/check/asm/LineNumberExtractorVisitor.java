package com.example.ecommerce.check.asm;

import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.util.Optional;

public class LineNumberExtractorVisitor extends ClassVisitor {

    private final String methodName;
    private final String methodDesc;
    private Integer lineNumber;

    public LineNumberExtractorVisitor(String methodName, String methodDesc) {
        super(Opcodes.ASM9);
        this.methodName = methodName;
        this.methodDesc = methodDesc;
    }

    @Override
    public MethodVisitor visitMethod(int access, String name, String descriptor,
                                     String signature, String[] exceptions) {
        if (name.equals(methodName) && descriptor.equals(methodDesc)) {
            return new MethodVisitor(Opcodes.ASM9) {
                @Override
                public void visitLineNumber(int line, Label start) {
                    if (lineNumber == null) {
                        lineNumber = line;
                    }
                    super.visitLineNumber(line, start);
                }
            };
        }
        return null;
    }

    public Optional<Integer> getLineNumber() {
        return Optional.ofNullable(lineNumber);
    }
}
