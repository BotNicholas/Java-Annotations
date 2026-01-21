package org.botnicholas.projects.annotations.utils.reflection;

import java.io.File;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class ReftectionUtils {
    private ReftectionUtils() {}

    //todo: https://forums.oracle.com/ords/apexds/post/list-classes-in-package-5433
    public static List<Class<?>> getClasses(final String packageName) throws URISyntaxException, ClassNotFoundException {
        var classes = new ArrayList<Class<?>>();
        var classLoader = Thread.currentThread().getContextClassLoader();

        if (packageName == null) {
            throw new IllegalArgumentException("Package name cannot be null");
        }
        if (classLoader == null) {
            throw new IllegalArgumentException("ClassLoader cannot be found");
        }

        var formattedPackage = packageName.replaceAll("\\.", "/");
        var packageResource = classLoader.getResource(formattedPackage);

        if (packageResource == null) {
            throw new IllegalArgumentException("Resource not found: " + packageName);
        }

        var packageDir = new File(packageResource.toURI());

        if (packageDir.exists()) {
            var files = packageDir.listFiles();

            for (var file : files) {
                if (file.getName().endsWith(".class")) {
                    var formattedClass = getNextPackagePath(packageName, file.getName().substring(0, file.getName().length() - 6));
                    classes.add(Class.forName(formattedClass));
                } else if (file.isDirectory()) {
                    classes.addAll(getClasses(getNextPackagePath(packageName, file.getName())));
                }
            }
        } else {
            throw new IllegalArgumentException("Resource not found: " + packageName);
        }

        return classes;
    }

    private static String getNextPackagePath(final String basePackage, final String nextPath) {
        if (basePackage == null || basePackage.isBlank()) {
            return nextPath;
        } else {
            return basePackage + "." + nextPath;
        }
    }
}
