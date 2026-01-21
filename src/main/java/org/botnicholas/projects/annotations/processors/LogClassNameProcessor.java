package org.botnicholas.projects.annotations.processors;

import org.botnicholas.projects.annotations.LogClassName;
import org.botnicholas.projects.annotations.utils.reflection.ReftectionUtils;

import java.net.URISyntaxException;

public class LogClassNameProcessor {
    public static void startProcessing(final String basePackage) throws URISyntaxException, ClassNotFoundException {
        var classes = ReftectionUtils.getClasses(basePackage);

        for (Class<?> aClass : classes) {
            LogClassName aAnnotation = aClass.getAnnotation(LogClassName.class);

            if (aAnnotation != null) {
                performLogic(() -> System.out.println(aAnnotation.prefix() + aClass.getName()));
            }
        }
    }

    private static void performLogic(final Runnable runnable) {
        runnable.run();
    }
}
