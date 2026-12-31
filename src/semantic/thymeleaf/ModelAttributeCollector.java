package semantic.thymeleaf;

import ast.ASTNode;
import ast.java.JavaLiteralNode;
import ast.java.JavaMethodCallNode;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

public final class ModelAttributeCollector {

    public Set<String> collect(Collection<ASTNode> compilationUnits) {
        Set<String> attributes = new LinkedHashSet<>();

        for (ASTNode root : compilationUnits) {
            collectFromNode(root, attributes);
        }

        return attributes;
    }

    private void collectFromNode(ASTNode node, Set<String> attributes) {
        if (node == null) {
            return;
        }

        if (node instanceof JavaMethodCallNode call
                && "model".equals(call.getReceiver())
                && "addAttribute".equals(call.getMethodName())
                && !call.getArguments().isEmpty()
                && call.getArguments().get(0) instanceof JavaLiteralNode literal) {

            String value = literal.getValue();

            if (value != null && value.length() >= 2
                    && value.startsWith("\"") && value.endsWith("\"")) {
                attributes.add(value.substring(1, value.length() - 1));
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectFromNode(child, attributes);
        }
    }
}