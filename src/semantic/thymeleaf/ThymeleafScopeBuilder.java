
package semantic.thymeleaf;

import ast.ASTNode;
import ast.html.HTMLElementNode;
import ast.html.ThymeleafEachNode;
import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;
import semantic.symbols.Scope;
import semantic.symbols.ScopeKind;
import semantic.symbols.Symbol;
import semantic.symbols.SymbolKind;
import semantic.symbols.SymbolNamespace;
import semantic.symbols.SymbolTable;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

public final class ThymeleafScopeBuilder {

    private final SymbolTable symbolTable;
    private final AnalysisContext context;

    private final Map<ASTNode, Scope> scopeByNode =
            new IdentityHashMap<>();

    public ThymeleafScopeBuilder(
            SymbolTable symbolTable,
            AnalysisContext context
    ) {
        this.symbolTable = Objects.requireNonNull(symbolTable);
        this.context = Objects.requireNonNull(context);
    }

    public void build(ASTNode root, String filePath) {
        Objects.requireNonNull(root);
        scopeByNode.clear();
        visit(root, symbolTable.getGlobalScope(), filePath);
    }

    private void visit(
            ASTNode node,
            Scope currentScope,
            String filePath
    ) {
        scopeByNode.put(node, currentScope);

        if (node instanceof HTMLElementNode element) {
            visitElement(element, currentScope, filePath);
            return;
        }

        for (ASTNode child : node.getChildren()) {
            visit(child, currentScope, filePath);
        }
    }

    private void visitElement(
            HTMLElementNode element,
            Scope parentScope,
            String filePath
    ) {
        Scope elementScope = parentScope;

        ThymeleafEachNode eachNode = element.getChildren().stream()
                .filter(ThymeleafEachNode.class::isInstance)
                .map(ThymeleafEachNode.class::cast)
                .findFirst()
                .orElse(null);

        if (eachNode != null) {
            elementScope = new Scope(ScopeKind.LOOP, parentScope,
                    "th:each (line " + eachNode.getLineNumber() + ")");
            scopeByNode.put(eachNode, elementScope);

            String variableName = eachNode.getVariableName();

            if (variableName != null
                    && variableName.trim().matches(
                    "[a-zA-Z_$][a-zA-Z0-9_$]*")) {
                Symbol symbol = new Symbol(
                        variableName.trim(),
                        SymbolKind.LOOP_VARIABLE,
                        SymbolNamespace.VALUE,
                        null,
                        null,
                        filePath,
                        eachNode.getLineNumber()
                );

                if (!elementScope.define(symbol)) {
                    context.report(
                            DiagnosticCode.DUPLICATE_VARIABLE,
                            DiagnosticSeverity.ERROR,
                            "Duplicate Thymeleaf loop variable: "
                                    + variableName,
                            filePath,
                            eachNode.getLineNumber()
                    );
                }
            }
        }

        scopeByNode.put(element, elementScope);

        for (ASTNode child : element.getChildren()) {
            if (child == eachNode) {
                continue;
            }

            visit(child, elementScope, filePath);
        }
    }

    public Scope getScope(ASTNode node) {
        return scopeByNode.get(node);
    }

    public Map<ASTNode, Scope> getScopeMappings() {
        return Map.copyOf(scopeByNode);
    }
}
