
package semantic.project;

import ast.ASTNode;
import ast.html.HTMLAttributeNode;
import ast.html.HTMLElementNode;
import ast.html.ThymeleafAttributeNode;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;

public final class ControllerTemplateAnalyzer {

//    private static final Pattern LINK_PATH =
//            Pattern.compile("@\\{([^}]*)}");

    private final AnalysisContext context;
    private final List<RouteCollector.Route> routes;

    public ControllerTemplateAnalyzer(
            AnalysisContext context,
            List<RouteCollector.Route> routes
    ) {
        this.context = context;
        this.routes = List.copyOf(routes);
    }

    public void analyze(Map<Path, ASTNode> templates) {
        if (templates == null) {
            return;
        }

        for (Map.Entry<Path, ASTNode> entry : templates.entrySet()) {
            visit(entry.getValue(), entry.getKey().toString());
        }
    }

    // Every returned view name must match a template (or a route for redirects)
    public void analyzeViews(List<ViewCollector.View> views,
                             Map<Path, ASTNode> templates) {
        for (ViewCollector.View view : views) {
            if (view.isRedirect()) {
                String path = view.viewName().substring(view.viewName().indexOf(':') + 1);

                if (routes.stream().noneMatch(route -> route.httpMethod().equals("GET")
                        && normalizePath(route.path()).equals(normalizePath(path)))) {
                    context.report(DiagnosticCode.UNRESOLVED_ROUTE, DiagnosticSeverity.ERROR,
                            "Redirect to unknown route: " + path,
                            view.file(), view.lineNumber());
                }
            } else if (templates.keySet().stream()
                    .noneMatch(template -> matches(template, view.viewName()))) {
                context.report(DiagnosticCode.UNRESOLVED_TEMPLATE, DiagnosticSeverity.ERROR,
                        "Template not found for view '" + view.viewName()
                                + "' returned by " + view.handler(),
                        view.file(), view.lineNumber());
            }
        }
    }

    public static boolean matches(Path template, String viewName) {
        String path = "/" + template.toString().replace('\\', '/');
        String view = viewName.startsWith("/") ? viewName : "/" + viewName;
        return path.endsWith(view + ".html") || path.endsWith(view + ".htm");
    }

    private void visit(ASTNode node, String filePath) {
        if (node == null) {
            return;
        }

        if (node instanceof HTMLElementNode element) {
            analyzeElement(element, filePath);
        }

        for (ASTNode child : node.getChildren()) {
            visit(child, filePath);
        }
    }
    private void analyzeElement(
            HTMLElementNode element,
            String filePath
    ) {
        for (ASTNode child : element.getChildren()) {
            if (!(child instanceof ThymeleafAttributeNode attribute)) {
                continue;
            }

            String name = attribute.getName();
            String value = attribute.getRawValue();

            if ("th:href".equals(name)) {
                String path = extractPath(value);

                if (path != null && !isStaticResource(path)) {
                    checkRoute(value, "GET", filePath,
                            attribute.getLineNumber());
                }
            }

            if ("th:action".equals(name)) {
                String method = getFormMethod(element);

                checkRoute(value, method, filePath,
                        attribute.getLineNumber());
            }
        }
    }

    private boolean isStaticResource(String path) {
        return path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/images/")
                || path.startsWith("/webjars/");
    }
    private String getFormMethod(HTMLElementNode element) {
        for (ASTNode child : element.getChildren()) {
            if (child instanceof HTMLAttributeNode attribute
                    && "method".equalsIgnoreCase(attribute.getName())) {

                String method = attribute.getRawValue();

                if (method != null && !method.isBlank()) {
                    return method.trim().toUpperCase();
                }
            }
        }

        return "GET";
    }

    private void checkRoute(
            String expression,
            String httpMethod,
            String filePath,
            int lineNumber
    ) {
        String path = extractPath(expression);

        if (path == null) {
            return;
        }

        boolean found = routes.stream().anyMatch(route ->
                route.httpMethod().equals(httpMethod)
                        && normalizePath(route.path())
                        .equals(normalizePath(path))
        );

        if (!found) {
            context.report(
                    DiagnosticCode.UNRESOLVED_ROUTE,
                    DiagnosticSeverity.ERROR,
                    "No matching route found for "
                            + httpMethod + " " + path,
                    filePath,
                    lineNumber
            );
        }
    }
    private String extractPath(String expression) {
        if (expression == null) {
            return null;
        }

        String value = expression.trim();

        if (!value.startsWith("@{") || !value.endsWith("}")) {
            return null;
        }

        // Remove Thymeleaf URL expression wrapper.
        String path = value.substring(2, value.length() - 1).trim();

        // Remove URL parameters, e.g. (id=${item.id}).
        int parameterIndex = path.indexOf('(');

        if (parameterIndex >= 0) {
            path = path.substring(0, parameterIndex).trim();
        }

        // Ignore dynamic paths that cannot be resolved statically.
        if (path.contains("${") || path.contains("*{")) {
            return null;
        }

        return path;
    }
    private String normalizePath(String path) {
        if (path == null || path.isBlank()) {
            return "/";
        }

        String normalized = path.trim().replaceAll("/{2,}", "/");

        if (!normalized.startsWith("/")) {
            normalized = "/" + normalized;
        }

        if (normalized.length() > 1 && normalized.endsWith("/")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }

        return normalized;
    }
}
