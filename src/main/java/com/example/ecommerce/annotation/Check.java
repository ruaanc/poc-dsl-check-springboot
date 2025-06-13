package com.example.ecommerce.annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Repeatable(Checks.class)
public @interface Check {
    String validation();
    String[] args() default {};
    String mockValues() default "{}";
}
