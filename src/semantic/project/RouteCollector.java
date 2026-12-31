
package semantic.project;

import ast.ASTNode;
import ast.java.JavaAnnotationNode;
import ast.java.JavaClassNode;
import ast.java.JavaMethodNode;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class RouteCollector {

    public record Route(
            String controllerName,
            String methodName,
            String httpMethod,
            String path,
            int lineNumber
    ) {}

    private static final Set<String> HTTP_MAPPINGS = Set.of(
            "GetMapping",
            "PostMapping",
            "PutMapping",
            "DeleteMapping",
            "PatchMapping"
    );

    public List<Route> collect(Iterable<ASTNode> compilationUnits) {
        List<Route> routes = new ArrayList<>();

        if (compilationUnits == null) {
            return routes;
        }

        for (ASTNode root : compilationUnits) {
            collectFromNode(root, routes);
        }

        return List.copyOf(routes);
    }

    private void collectFromNode(ASTNode node, List<Route> routes) {
        if (node == null) {
            return;
        }

        if (node instanceof JavaClassNode classNode) {
            collectFromClass(classNode, routes);
        }

        for (ASTNode child : node.getChildren()) {
            collectFromNode(child, routes);
        }
    }

    private void collectFromClass(
            JavaClassNode classNode,
            List<Route> routes
    ) {
        Set<String> classPaths = new LinkedHashSet<>();
        classPaths.add("");

        for (ASTNode child : classNode.getChildren()) {
            if (child instanceof JavaAnnotationNode annotation
                    && simpleName(annotation.getAnnotationName())
                    .equals("RequestMapping")) {

                Set<String> paths = extractPaths(annotation);

                if (!paths.isEmpty()) {
                    classPaths = paths;
                }
            }
        }

        for (ASTNode child : classNode.getChildren()) {
            if (child instanceof JavaMethodNode methodNode) {
                collectFromMethod(
                        classNode,
                        methodNode,
                        classPaths,
                        routes
                );
            }
        }
    }

    private void collectFromMethod(
            JavaClassNode classNode,
            JavaMethodNode methodNode,
            Set<String> classPaths,
            List<Route> routes
    ) {
        for (ASTNode child : methodNode.getChildren()) {
            if (!(child instanceof JavaAnnotationNode annotation)) {
                continue;
            }

            String annotationName =
                    simpleName(annotation.getAnnotationName());

            String httpMethod = httpMethod(annotationName);

            if (httpMethod == null) {
                continue;
            }

            Set<String> methodPaths = extractPaths(annotation);

            for (String classPath : classPaths) {
                for (String methodPath : methodPaths) {
                    routes.add(new Route(
                            classNode.getClassName(),
                            methodNode.getMethodName(),
                            httpMethod,
                            combinePaths(classPath, methodPath),
                            methodNode.getLineNumber()
                    ));
                }
            }
        }
    }

    private Set<String> extractPaths(JavaAnnotationNode annotation) {
        Set<String> paths = new LinkedHashSet<>();

        for (String argument : annotation.getArguments()) {
            String value = argument.trim();

            if (value.startsWith("value=")) {
                value = value.substring("value=".length());
            } else if (value.startsWith("path=")) {
                value = value.substring("path=".length());
            } else if (value.contains("=")) {
                continue;
            }

            extractStringLiterals(value, paths);
        }

        if (paths.isEmpty()) {
            paths.add("");
        }

        return paths;
    }

    private void extractStringLiterals(
            String value,
            Set<String> paths
    ) {
        java.util.regex.Matcher matcher =
                java.util.regex.Pattern
                        .compile("\"([^\"\\\\]*(?:\\\\.[^\"\\\\]*)*)\"")
                        .matcher(value);

        while (matcher.find()) {
            paths.add(matcher.group(1));
        }
    }

    private String httpMethod(String annotationName) {
        return switch (annotationName) {
            case "GetMapping" -> "GET";
            case "PostMapping" -> "POST";
            case "PutMapping" -> "PUT";
            case "DeleteMapping" -> "DELETE";
            case "PatchMapping" -> "PATCH";
            case "RequestMapping" -> "ANY";
            default -> null;
        };
    }

    private String simpleName(String annotationName) {
        int index = annotationName.lastIndexOf('.');
        return index >= 0
                ? annotationName.substring(index + 1)
                : annotationName;
    }

    private String combinePaths(String classPath, String methodPath) {
        String first = classPath == null ? "" : classPath.trim();
        String second = methodPath == null ? "" : methodPath.trim();

        String combined = (first + "/" + second)
                .replaceAll("/{2,}", "/");

        if (combined.isEmpty()) {
            return "/";
        }

        if (!combined.startsWith("/")) {
            combined = "/" + combined;
        }

        if (combined.length() > 1 && combined.endsWith("/")) {
            combined = combined.substring(0, combined.length() - 1);
        }

        return combined;
    }
}
