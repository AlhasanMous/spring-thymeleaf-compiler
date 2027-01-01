package semantic.css;

import semantic.symbols.Symbol;
import semantic.symbols.SymbolKind;
import semantic.symbols.SymbolTable;
import ast.ASTNode;
import ast.css.CSSAtRuleNode;
import ast.css.CSSDeclarationNode;
import semantic.SemanticAnalysisResult;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CSSSemanticAnalyzer {

    private final SymbolTable symbolTable = new SymbolTable();

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    private void defineSymbols(ASTNode node, String filePath) {
        if (node instanceof CSSDeclarationNode declaration
                && declaration.getPropertyName().trim().startsWith("--")) {
            symbolTable.define(new Symbol(declaration.getPropertyName().trim(),
                    SymbolKind.CSS_VARIABLE, declaration.getValue(),
                    filePath, declaration.getLineNumber()));
        }

        if (node instanceof CSSAtRuleNode atRule
                && "@keyframes".equalsIgnoreCase(atRule.getAtRuleName())) {
            Matcher matcher = Pattern
                    .compile("@keyframes([\\w-]+)", Pattern.CASE_INSENSITIVE)
                    .matcher(atRule.getRuleData());

            if (matcher.find()) {
                symbolTable.define(new Symbol(matcher.group(1),
                        SymbolKind.CSS_ANIMATION, null,
                        filePath, atRule.getLineNumber()));
            }
        }

        for (ASTNode child : node.getChildren()) {
            defineSymbols(child, filePath);
        }
    }

    public SemanticAnalysisResult analyze(ASTNode root, String filePath) {
        AnalysisContext context = new AnalysisContext();

        if (root == null) {
            return new SemanticAnalysisResult(context.getDiagnosticCollector());
        }

        Set<String> variables = new HashSet<>();
        Set<String> animations = new HashSet<>();

        collectDefinitions(root, variables, animations);
        defineSymbols(root, filePath);

        checkDeclarations(root, variables, animations, context, filePath);

        return new SemanticAnalysisResult(context.getDiagnosticCollector());
    }

    private void collectDefinitions(
            ASTNode node,
            Set<String> variables,
            Set<String> animations
    ) {
        if (node instanceof CSSDeclarationNode declaration) {
            String property = declaration.getPropertyName().trim();

            if (property.startsWith("--")) {
                variables.add(property);
            }
        }

        if (node instanceof CSSAtRuleNode atRule
                && "@keyframes".equalsIgnoreCase(atRule.getAtRuleName())) {

            Matcher matcher = Pattern
                    .compile("@keyframes([\\w-]+)", Pattern.CASE_INSENSITIVE)
                    .matcher(atRule.getRuleData());

            if (matcher.find()) {
                animations.add(matcher.group(1));
            }
        }

        for (ASTNode child : node.getChildren()) {
            collectDefinitions(child, variables, animations);
        }
    }

    private void checkDeclarations(
            ASTNode node,
            Set<String> variables,
            Set<String> animations,
            AnalysisContext context,
            String filePath
    ) {
        if (node instanceof CSSDeclarationNode declaration) {
            String property = declaration.getPropertyName().trim();
            String value = declaration.getValue();

            Matcher variableMatcher = Pattern
                    .compile("var\\(\\s*(--[\\w-]+)")
                    .matcher(value);

            while (variableMatcher.find()) {
                String variable = variableMatcher.group(1);

                if (!variables.contains(variable)) {
                    context.report(
                            DiagnosticCode.UNDEFINED_CSS_VARIABLE,
                            DiagnosticSeverity.ERROR,
                            "Undefined CSS variable: " + variable,
                            filePath,
                            declaration.getLineNumber()
                    );
                }
            }

            if (property.equalsIgnoreCase("animation-name")) {
                for (String name : value.split(",")) {
                    String animation = name.trim();

                    if (!animation.isEmpty()
                            && !animation.equalsIgnoreCase("none")
                            && !animations.contains(animation)) {

                        context.report(
                                DiagnosticCode.UNRESOLVED_ANIMATION,
                                DiagnosticSeverity.WARNING,
                                "Undefined animation: " + animation,
                                filePath,
                                declaration.getLineNumber()
                        );
                    }
                }
            }
        }

        for (ASTNode child : node.getChildren()) {
            checkDeclarations(child, variables, animations, context, filePath);
        }
    }
}
