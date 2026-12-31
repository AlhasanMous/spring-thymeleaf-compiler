package semantic.thymeleaf;

import ast.ASTNode;
import ast.html.HTMLElementNode;
import ast.html.ThymeleafAttributeNode;
import ast.html.ThymeleafEachNode;
import ast.html.ThymeleafExpressionNode;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;
import semantic.symbols.Scope;

import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ThymeleafSemanticAnalyzer {

    private static final Pattern VARIABLE_EXPRESSION =
            Pattern.compile("(\\$|\\*)\\{([^{}]*)}");

    private static final Pattern ROOT_VARIABLE =
            Pattern.compile("^\\s*([a-zA-Z_$][a-zA-Z0-9_$]*)");

    private final ThymeleafScopeBuilder scopeBuilder;
    private final AnalysisContext context;
    private final Set<String> knownModelAttributes;

    public ThymeleafSemanticAnalyzer(
            ThymeleafScopeBuilder scopeBuilder,
            AnalysisContext context,
            Set<String> knownModelAttributes
    ) {
        this.scopeBuilder = Objects.requireNonNull(scopeBuilder);
        this.context = Objects.requireNonNull(context);
        this.knownModelAttributes =
                Set.copyOf(Objects.requireNonNull(knownModelAttributes));
    }

    public void analyze(ASTNode root, String filePath) {
        Objects.requireNonNull(root);
        visit(root, filePath, false);
    }

    private void visit(
            ASTNode node,
            String filePath,
            boolean selectionContext
    ) {
        boolean currentSelectionContext = selectionContext;

        if (node instanceof HTMLElementNode element) {
            currentSelectionContext =
                    selectionContext || hasThObject(element);
        }

        if (node instanceof ThymeleafEachNode eachNode) {
            analyzeEach(eachNode, filePath);
        }

        if (node instanceof ThymeleafExpressionNode expressionNode) {
            analyzeExpression(
                    expressionNode.getRawText(),
                    scopeBuilder.getScope(expressionNode),
                    filePath,
                    expressionNode.getLineNumber(),
                    currentSelectionContext
            );
        }

        for (ASTNode child : node.getChildren()) {
            visit(child, filePath, currentSelectionContext);
        }
    }

    private boolean hasThObject(HTMLElementNode element) {
        return element.getChildren().stream()
                .filter(ThymeleafAttributeNode.class::isInstance)
                .map(ThymeleafAttributeNode.class::cast)
                .anyMatch(attribute ->
                        "th:object".equals(attribute.getName()));
    }

    private void analyzeEach(
            ThymeleafEachNode eachNode,
            String filePath
    ) {
        String variableName = eachNode.getVariableName();
        String iterableExpression = eachNode.getIterableExpression();

        if (variableName == null
                || !variableName.trim().matches(
                "[a-zA-Z_$][a-zA-Z0-9_$]*")) {

            context.report(
                    DiagnosticCode.INVALID_THYMELEAF_EXPRESSION,
                    DiagnosticSeverity.ERROR,
                    "Invalid th:each variable name: " + variableName,
                    filePath,
                    eachNode.getLineNumber()
            );
        }

        if (iterableExpression == null || iterableExpression.isBlank()) {
            context.report(
                    DiagnosticCode.INVALID_THYMELEAF_EXPRESSION,
                    DiagnosticSeverity.ERROR,
                    "Missing iterable expression in th:each",
                    filePath,
                    eachNode.getLineNumber()
            );
            return;
        }

        Scope eachScope = scopeBuilder.getScope(eachNode);

        Scope parentScope = eachScope == null
                ? null
                : eachScope.getParent();

        analyzeExpression(
                iterableExpression,
                parentScope,
                filePath,
                eachNode.getLineNumber(),
                false
        );
    }
    private void analyzeExpression(
            String rawExpression,
            Scope scope,
            String filePath,
            int lineNumber,
            boolean selectionContext
    ) {
        if (rawExpression == null || rawExpression.isBlank()) {
            return;
        }

        if (hasMalformedExpression(rawExpression)) {
            context.report(
                    DiagnosticCode.INVALID_THYMELEAF_EXPRESSION,
                    DiagnosticSeverity.ERROR,
                    "Malformed Thymeleaf expression: " + rawExpression,
                    filePath,
                    lineNumber
            );
            return;
        }

        Matcher matcher = VARIABLE_EXPRESSION.matcher(rawExpression);

        while (matcher.find()) {
            boolean selectionExpression = "*".equals(matcher.group(1));

            if (selectionExpression) {
                if (!selectionContext) {
                    context.report(
                            DiagnosticCode.INVALID_THYMELEAF_EXPRESSION,
                            DiagnosticSeverity.ERROR,
                            "Selection expression requires th:object: "
                                    + matcher.group(),
                            filePath,
                            lineNumber
                    );
                }

                continue;
            }

            String expressionBody = matcher.group(2).trim();

            Matcher rootMatcher =
                    ROOT_VARIABLE.matcher(expressionBody);

            if (!rootMatcher.find()) {
                continue;
            }

            String variableName = rootMatcher.group(1);

            boolean knownModelAttribute =
                    knownModelAttributes.contains(variableName);

            boolean knownScopedVariable =
                    scope != null
                            && scope.resolve(variableName).isPresent();

            if (!knownModelAttribute && !knownScopedVariable) {
                context.report(
                        DiagnosticCode.UNRESOLVED_THYMELEAF_VARIABLE,
                        DiagnosticSeverity.ERROR,
                        "Unresolved Thymeleaf variable: " + variableName,
                        filePath,
                        lineNumber
                );
            }
        }
    }

    private boolean hasMalformedExpression(String expression) {
        for (int i = 0; i < expression.length() - 1; i++) {
            boolean expressionStart =
                    expression.startsWith("${", i)
                            || expression.startsWith("*{", i)
                            || expression.startsWith("@{", i)
                            || expression.startsWith("#{", i)
                            || expression.startsWith("~{", i);

            if (!expressionStart) {
                continue;
            }

            int depth = 1;
            int j = i + 2;

            while (j < expression.length() && depth > 0) {
                char current = expression.charAt(j);

                if (current == '{') {
                    depth++;
                } else if (current == '}') {
                    depth--;
                }

                j++;
            }

            if (depth != 0) {
                return true;
            }

            String body = expression.substring(i + 2, j - 1);

            if (body.isBlank()) {
                return true;
            }
        }

        return false;
    }
}