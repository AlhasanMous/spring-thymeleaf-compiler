package semantic.project;

import ast.ASTNode;
import ast.java.*;

import java.util.*;

// Finds, for every handler method of a @Controller, the returned view name
// and the model attributes that method passes to it.
public final class ViewCollector {

    public record View(String handler, String viewName,
                       Set<String> attributes, String file, int lineNumber) {

        public boolean isRedirect() {
            return viewName.startsWith("redirect:") || viewName.startsWith("forward:");
        }
    }

    private static final Set<String> MAPPINGS = Set.of(
            "GetMapping", "PostMapping", "PutMapping",
            "DeleteMapping", "PatchMapping", "RequestMapping");

    public List<View> collect(Map<java.nio.file.Path, ASTNode> units) {
        List<View> views = new ArrayList<>();
        units.forEach((path, root) -> visit(root, path.toString(), views));
        return views;
    }

    private void visit(ASTNode node, String file, List<View> views) {
        if (node instanceof JavaClassNode type && hasAnnotation(type, Set.of("Controller"))) {
            for (ASTNode member : type.getChildren()) {
                if (member instanceof JavaMethodNode method && hasAnnotation(method, MAPPINGS)) {
                    collectMethod(type, method, file, views);
                }
            }
        }

        for (ASTNode child : node.getChildren()) {
            visit(child, file, views);
        }
    }

    private void collectMethod(JavaClassNode type, JavaMethodNode method,
                               String file, List<View> views) {
        Set<String> attributes = new LinkedHashSet<>();

        // @ModelAttribute parameters are added to the model by Spring
        for (ASTNode child : method.getChildren()) {
            if (child instanceof JavaParameterNode parameter
                    && hasAnnotation(parameter, Set.of("ModelAttribute"))) {
                String t = parameter.getDataType();
                attributes.add(Character.toLowerCase(t.charAt(0)) + t.substring(1));
            }
        }

        collectAttributes(method, attributes);
        collectReturns(method, type.getClassName() + "." + method.getMethodName(),
                attributes, file, views);
    }

    private void collectAttributes(ASTNode node, Set<String> attributes) {
        attributes.addAll(new semantic.thymeleaf.ModelAttributeCollector()
                .collect(List.of(node)));
    }

    private void collectReturns(ASTNode node, String handler, Set<String> attributes,
                                String file, List<View> views) {
        if (node instanceof JavaReturnNode ret && !ret.getChildren().isEmpty()
                && ret.getChildren().get(0) instanceof JavaLiteralNode literal
                && "STRING".equals(literal.getLiteralType())) {
            String value = literal.getValue();
            views.add(new View(handler, value.substring(1, value.length() - 1),
                    attributes, file, ret.getLineNumber()));
        }

        for (ASTNode child : node.getChildren()) {
            collectReturns(child, handler, attributes, file, views);
        }
    }

    private boolean hasAnnotation(ASTNode node, Set<String> names) {
        return node.getChildren().stream()
                .filter(JavaAnnotationNode.class::isInstance)
                .map(a -> ((JavaAnnotationNode) a).getAnnotationName())
                .anyMatch(n -> names.contains(n.substring(n.lastIndexOf('.') + 1)));
    }
}
