package org.botnicholas.projects.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * RetentionPolicy.SOURCE - for compiler notes, code generation or styles check - live only in the source code, don't appear at the .class and is not accessible in the runtime
 * RetentionPolicy.CLASS - used by bytecode tools and needed for JVM  or Frameworks at class load stage. Not accessible in the runtime => Not visible for reflection. present in the .class and the source code
 * RetentionPolicy.RUNTIME - present in .class as well as in source code. accessible in the runtime => for the reflection.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface LogClassName {
    String prefix() default "Hello from ";
}
