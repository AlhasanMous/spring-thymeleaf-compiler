
package semantic.project;

import ast.ASTNode;
import ast.java.JavaClassNode;
import ast.java.JavaLiteralNode;
import ast.java.JavaMethodCallNode;
import ast.java.JavaMethodNode;
import ast.java.JavaReturnNode;
import ast.html.ThymeleafEachNode;
import ast.html.ThymeleafExpressionNode;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ControllerTemplateBindingAnalyzer {

    private static final Pattern MODEL_REFERENCE =
            Pattern.compile("\\$\\{\\s*([\\w$]+)");

    private final AnalysisContext context;
    private final Map<Path, ASTNode> javaCompilationUnits;
    private final Map<Path, ASTNode> htmlTemplates;

    public ControllerTemplateBindingAnalyzer(
            AnalysisContext context,
            Map<Path, ASTNode> javaCompilationUnits,
            Map<Path, ASTNode> htmlTemplates
    ) {
        this.context = context;
        this.javaCompilationUnits = javaCompilationUnits;
        this.htmlTemplates = htmlTemplates;
    }

    public void analyze() {
        if (context == null
                || javaCompilationUnits == null
                || htmlTemplates == null) {
            return;
        }

        for (ASTNode compilationUnit : javaCompilationUnits.values()) {
            collectControllerBindings(compilationUnit);
        }
    }

    private void collectControllerBindings(ASTNode node) {
        if (node == null) {
            return;
        }

        if (node instanceof JavaClassNode classNode) {
            for (ASTNode child : classNode.getChildren()) {
                if (child instanceof JavaMethodNode methodNode) {
                    analyzeMethod(classNode, methodNode);
                }
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectControllerBindings(child);
        }
    }

    private void analyzeMethod(
            JavaClassNode classNode,
            JavaMethodNode methodNode
    ) {
        Set<String> returnedTemplates = new HashSet<>();
        Set<String> methodAttributes = new HashSet<>();

        collectMethodData(
                methodNode,
                returnedTemplates,
                methodAttributes
        );

        for (String templateName : returnedTemplates) {
            Path templatePath = findTemplate(templateName);

            if (templatePath == null) {
                continue;
            }

            ASTNode templateRoot = htmlTemplates.get(templatePath);

            Set<String> usedAttributes = new HashSet<>();
            Set<String> localVariables = new HashSet<>();

            collectTemplateData(
                    templateRoot,
                    usedAttributes,
                    localVariables
            );

            usedAttributes.removeAll(localVariables);

            for (String attribute : usedAttributes) {
                if (!methodAttributes.contains(attribute)) {
                    context.report(
                            DiagnosticCode.UNRESOLVED_MODEL_REFERENCE,
                            DiagnosticSeverity.ERROR,
                            "Template '" + templateName
                                    + "' uses model attribute '"
                                    + attribute
                                    + "' which is not added by controller method "
                                    + classNode.getClassName()
                                    + "." + methodNode.getMethodName(),
                            templatePath.toString(),
                            templateRoot.getLineNumber()
                    );
                }
            }
        }
    }

    private void collectMethodData(
            ASTNode node,
            Set<String> templates,
            Set<String> attributes
    ) {
        if (node == null) {
            return;
        }

        if (node instanceof JavaReturnNode returnNode) {
            for (ASTNode child : returnNode.getChildren()) {
                if (child instanceof JavaLiteralNode literal) {
                    String value = unquote(literal.getValue());

                    if (isViewName(value)) {
                        templates.add(value);
                    }
                }
            }
        }

        if (node instanceof JavaMethodCallNode callNode
                && "model".equals(callNode.getReceiver())
                && "addAttribute".equals(callNode.getMethodName())
                && !callNode.getArguments().isEmpty()
                && callNode.getArguments().get(0)
                instanceof JavaLiteralNode literal) {

            String attribute = unquote(literal.getValue());

            if (attribute != null && !attribute.isBlank()) {
                attributes.add(attribute);
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectMethodData(child, templates, attributes);
        }
    }

    private void collectTemplateData(
            ASTNode node,
            Set<String> usedAttributes,
            Set<String> localVariables
    ) {
        if (node == null) {
            return;
        }

        if (node instanceof ThymeleafEachNode eachNode) {
            if (eachNode.getVariableName() != null) {
                localVariables.add(eachNode.getVariableName().trim());
            }

            extractReferences(
                    eachNode.getIterableExpression(),
                    usedAttributes
            );
        }

        if (node instanceof ThymeleafExpressionNode expressionNode) {
            extractReferences(
                    expressionNode.getRawText(),
                    usedAttributes
            );
        }

        for (ASTNode child : node.getChildren()) {
            collectTemplateData(child, usedAttributes, localVariables);
        }
    }

    private void extractReferences(
            String expression,
            Set<String> attributes
    ) {
        if (expression == null) {
            return;
        }

        Matcher matcher = MODEL_REFERENCE.matcher(expression);

        while (matcher.find()) {
            String name = matcher.group(1);

            if (!isBuiltIn(name)) {
                attributes.add(name);
            }
        }
    }

    private boolean isBuiltIn(String name) {
        return Set.of(
                "param",
                "session",
                "application",
                "request"
        ).contains(name);
    }

    private Path findTemplate(String templateName) {
        for (Path path : htmlTemplates.keySet()) {
            String fileName = path.getFileName().toString();

            if (fileName.equalsIgnoreCase(templateName + ".html")
                    || fileName.equalsIgnoreCase(templateName + ".htm")) {
                return path;
            }
        }

        return null;
    }

    private boolean isViewName(String value) {
        return value != null
                && !value.isBlank()
                && !value.startsWith("redirect:")
                && !value.startsWith("forward:")
                && !value.contains("/");
    }

    private String unquote(String value) {
        if (value == null || value.length() < 2) {
            return value;
        }

        char first = value.charAt(0);
        char last = value.charAt(value.length() - 1);

        if ((first == '"' && last == '"')
                || (first == '\'' && last == '\'')) {
            return value.substring(1, value.length() - 1);
        }

        return value;
    }
}
