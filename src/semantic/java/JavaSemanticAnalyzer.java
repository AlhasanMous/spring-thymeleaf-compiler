package semantic.java;

import ast.ASTNode;
import ast.java.JavaArrayAccessNode;
import ast.java.JavaAssignmentNode;
import ast.java.JavaExpressionNode;
import ast.java.JavaLiteralNode;
import ast.java.JavaMethodNode;
import ast.java.JavaReturnNode;
import ast.java.JavaVariableNode;

import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;
import semantic.symbols.Scope;
import semantic.symbols.Symbol;

import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import ast.java.JavaLoopNode;

public final class JavaSemanticAnalyzer {

    private static final Pattern IDENTIFIER =
            Pattern.compile("[a-zA-Z_$][a-zA-Z0-9_$]*");

    private static final Set<String> NON_VARIABLE_NAMES = Set.of(
            "this", "super", "true", "false", "null",
            "break", "continue"
    );

    private final JavaScopeBuilder scopeBuilder;
    private final AnalysisContext context;

    private String filePath;

    public JavaSemanticAnalyzer(
            JavaScopeBuilder scopeBuilder,
            AnalysisContext context
    ) {
        this.scopeBuilder = Objects.requireNonNull(scopeBuilder);
        this.context = Objects.requireNonNull(context);
    }

    public void analyze(ASTNode root, String filePath) {
        Objects.requireNonNull(root);

        this.filePath = filePath;
        visit(root, null, null);
    }

    private void visit(
            ASTNode node,
            ASTNode parent,
            JavaMethodNode currentMethod
    ) {
        if (node == null) {
            return;
        }

        JavaMethodNode activeMethod = currentMethod;

        if (node instanceof JavaMethodNode methodNode) {
            activeMethod = methodNode;
        }

        if (node instanceof JavaVariableNode variableNode
                && !isEnhancedForVariable(variableNode, parent)) {
            checkVariableInitializer(variableNode);
        }
        if (node instanceof JavaAssignmentNode assignmentNode) {
            checkAssignment(assignmentNode);
        }

        if (node instanceof JavaReturnNode returnNode) {
            checkReturn(returnNode, activeMethod);
        }

        if (node instanceof JavaExpressionNode expressionNode) {
            checkVariableReference(expressionNode, parent);
        }

        for (ASTNode child : node.getChildren()) {
            visit(child, node, activeMethod);
        }
    }

    private void checkVariableReference(
            JavaExpressionNode node,
            ASTNode parent
    ) {
        // Identifier references are represented as leaf expression nodes.
        if (!node.getChildren().isEmpty()) {
            return;
        }

        String name = node.getOperator();

        if (name == null
                || !IDENTIFIER.matcher(name).matches()
                || NON_VARIABLE_NAMES.contains(name)) {
            return;
        }

        // A property-access expression may contain a class or object receiver.
        // Avoid reporting uncertain references here.
        if (parent instanceof JavaExpressionNode parentExpression
                && parentExpression.getOperator() != null
                && parentExpression.getOperator().startsWith(".")) {
            return;
        }

        Scope scope = scopeBuilder.getScope(node);

        if (scope == null) {
            return;
        }

        if (scope.resolve(name).isEmpty()) {
            report(
                    DiagnosticCode.UNRESOLVED_VARIABLE,
                    "Unresolved variable: " + name,
                    node.getLineNumber()
            );
        }
    }

    private void checkVariableInitializer(JavaVariableNode variable) {
        if (variable.getChildren().isEmpty()) {
            return;
        }

        ASTNode initializer = variable.getChildren().get(0);

        String expectedType = variable.getDataType();
        String actualType = inferType(initializer);

        if (isKnownType(expectedType)
                && isKnownType(actualType)
                && !isAssignable(expectedType, actualType)) {

            report(
                    DiagnosticCode.TYPE_MISMATCH,
                    "Cannot initialize variable '"
                            + variable.getVariableName()
                            + "' of type " + expectedType
                            + " with value of type " + actualType,
                    variable.getLineNumber()
            );
        }
    }

    private void checkAssignment(JavaAssignmentNode assignment) {
        if (assignment.getChildren().size() < 2) {
            return;
        }

        ASTNode left = assignment.getChildren().get(0);
        ASTNode right = assignment.getChildren().get(1);

        if (!isAssignableTarget(left)) {
            report(
                    DiagnosticCode.INVALID_ASSIGNMENT,
                    "Left side of assignment is not an assignable expression",
                    assignment.getLineNumber()
            );
            return;
        }

        String targetType = inferType(left);
        String valueType = inferType(right);

        if (isKnownType(targetType)
                && isKnownType(valueType)
                && !isAssignable(targetType, valueType)) {

            report(
                    DiagnosticCode.TYPE_MISMATCH,
                    "Cannot assign value of type " + valueType
                            + " to target of type " + targetType,
                    assignment.getLineNumber()
            );
        }
    }

    private boolean isAssignableTarget(ASTNode node) {
        if (node instanceof JavaArrayAccessNode) {
            return true;
        }

        if (node instanceof JavaExpressionNode expression) {
            String operator = expression.getOperator();

            if (operator == null) {
                return false;
            }

            if (expression.getChildren().isEmpty()) {
                return IDENTIFIER.matcher(operator).matches()
                        && !NON_VARIABLE_NAMES.contains(operator);
            }

            return operator.startsWith(".");
        }

        return false;
    }

    private void checkReturn(
            JavaReturnNode returnNode,
            JavaMethodNode method
    ) {
        if (method == null) {
            return;
        }

        String expectedType = normalizeType(method.getReturnType());

        boolean hasValue = !returnNode.getChildren().isEmpty();

        if ("void".equals(expectedType)) {
            if (hasValue) {
                report(
                        DiagnosticCode.INVALID_RETURN_TYPE,
                        "Void method cannot return a value",
                        returnNode.getLineNumber()
                );
            }

            return;
        }

        if (!hasValue) {
            report(
                    DiagnosticCode.INVALID_RETURN_TYPE,
                    "Method returning " + expectedType
                            + " must return a value",
                    returnNode.getLineNumber()
            );
            return;
        }

        String actualType = inferType(returnNode.getChildren().get(0));

        if (isKnownType(expectedType)
                && isKnownType(actualType)
                && !isAssignable(expectedType, actualType)) {

            report(
                    DiagnosticCode.INVALID_RETURN_TYPE,
                    "Expected return type " + expectedType
                            + " but found " + actualType,
                    returnNode.getLineNumber()
            );
        }
    }

    private String inferType(ASTNode node) {
        if (node == null) {
            return null;
        }

        if (node instanceof JavaLiteralNode literal) {
            return switch (literal.getLiteralType()) {
                case "INTEGER" -> "int";
                case "DECIMAL" -> "double";
                case "STRING" -> "String";
                case "CHAR" -> "char";
                case "BOOLEAN" -> "boolean";
                default -> null;
            };
        }

        if (node instanceof JavaExpressionNode expression) {
            String operator = expression.getOperator();

            if (operator == null) {
                return null;
            }

            if (expression.getChildren().isEmpty()
                    && IDENTIFIER.matcher(operator).matches()) {

                Scope scope = scopeBuilder.getScope(node);

                if (scope == null) {
                    return null;
                }

                return scope.resolve(operator)
                        .map(Symbol::getDataType)
                        .orElse(null);
            }

            // Property access and complex expressions are not inferred yet.
            return null;
        }

        if (node instanceof JavaVariableNode variable) {
            return variable.getDataType();
        }

        return null;
    }

    private boolean isAssignable(String target, String source) {
        target = normalizeType(target);
        source = normalizeType(source);

        if (target == null || source == null) {
            return true;
        }

        if (target.equals(source)) {
            return true;
        }

        if ("null".equals(source)) {
            return !isPrimitive(target);
        }

        if ("double".equals(target)) {
            return Set.of("byte", "short", "char", "int", "long", "float")
                    .contains(source);
        }

        if ("float".equals(target)) {
            return Set.of("byte", "short", "char", "int", "long")
                    .contains(source);
        }

        if ("long".equals(target)) {
            return Set.of("byte", "short", "char", "int")
                    .contains(source);
        }

        if ("int".equals(target)) {
            return Set.of("byte", "short", "char")
                    .contains(source);
        }

        if ("short".equals(target)) {
            return Set.of("byte").contains(source);
        }

        return false;
    }

    private boolean isPrimitive(String type) {
        return Set.of(
                "byte", "short", "int", "long",
                "float", "double", "char", "boolean"
        ).contains(normalizeType(type));
    }

    private boolean isKnownType(String type) {
        return type != null
                && !type.isBlank()
                && !"?".equals(type);
    }

    private String normalizeType(String type) {
        return type == null ? null : type.replaceAll("\\s+", "");
    }

    private void report(
            DiagnosticCode code,
            String message,
            int lineNumber
    ) {
        context.report(
                code,
                DiagnosticSeverity.ERROR,
                message,
                filePath,
                lineNumber
        );
    }

    private boolean isEnhancedForVariable(
            JavaVariableNode variable,
            ASTNode parent
    ) {
        return parent instanceof JavaLoopNode loop
                && "enhanced-for".equals(loop.getLoopType())
                && !loop.getChildren().isEmpty()
                && loop.getChildren().get(0) == variable;
    }
}
