
package semantic.java;

import ast.ASTNode;
import ast.java.JavaBlockNode;
import ast.java.JavaClassNode;
import ast.java.JavaConstructorNode;
import ast.java.JavaLoopNode;
import ast.java.JavaMethodNode;
import ast.java.JavaVariableNode;

import semantic.core.AnalysisContext;
import semantic.core.DiagnosticCode;
import semantic.core.DiagnosticSeverity;
import semantic.symbols.Scope;
import semantic.symbols.ScopeKind;
import semantic.symbols.Symbol;
import semantic.symbols.SymbolKind;
import semantic.symbols.SymbolNamespace;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

public final class JavaScopeBuilder {

    private final JavaDeclarationCollector declarationCollector;
    private final AnalysisContext context;

    private final Map<ASTNode, Scope> scopeByNode =
            new IdentityHashMap<>();

    private String filePath;

    public JavaScopeBuilder(
            JavaDeclarationCollector declarationCollector,
            AnalysisContext context
    ) {
        this.declarationCollector =
                Objects.requireNonNull(declarationCollector);
        this.context = Objects.requireNonNull(context);
    }

    public void build(ASTNode root, String filePath) {
        Objects.requireNonNull(root);

        this.filePath = filePath;
        scopeByNode.clear();

        visit(root, null);
    }

    public Scope getScope(ASTNode node) {
        return scopeByNode.get(node);
    }

    public Map<ASTNode, Scope> getScopeMappings() {
        return java.util.Collections.unmodifiableMap(
                new IdentityHashMap<>(scopeByNode)
        );
    }

    private void visit(ASTNode node, Scope currentScope) {
        if (node == null) {
            return;
        }

        if (node instanceof JavaClassNode
                || node instanceof JavaMethodNode
                || node instanceof JavaConstructorNode) {

            Scope declarationScope = declarationCollector.getScope(node);

            if (declarationScope == null) {
                declarationScope = currentScope;
            }

            scopeByNode.put(node, declarationScope);

            for (ASTNode child : node.getChildren()) {
                visit(child, declarationScope);
            }

            return;
        }

        if (node instanceof JavaLoopNode loopNode) {
            visitLoop(loopNode, currentScope);
            return;
        }

        if (node instanceof JavaBlockNode blockNode) {
            visitBlock(blockNode, currentScope);
            return;
        }

        if (node instanceof JavaVariableNode variableNode) {
            collectLocalVariable(variableNode, currentScope);
            return;
        }

        scopeByNode.put(node, currentScope);

        for (ASTNode child : node.getChildren()) {
            visit(child, currentScope);
        }
    }

    private void visitBlock(JavaBlockNode blockNode, Scope parentScope) {

        if (parentScope == null) {
            for (ASTNode child : blockNode.getChildren()) {
                visit(child, null);
            }
            return;
        }

        // A JavaBlockNode containing variables directly is a declaration group.
        // It does not introduce a lexical scope.
        if (isVariableDeclarationGroup(blockNode)) {
            scopeByNode.put(blockNode, parentScope);

            for (ASTNode child : blockNode.getChildren()) {
                visit(child, parentScope);
            }

            return;
        }

        Scope blockScope = new Scope(ScopeKind.BLOCK, parentScope);
        scopeByNode.put(blockNode, blockScope);

        for (ASTNode child : blockNode.getChildren()) {
            visit(child, blockScope);
        }
    }

    private boolean isVariableDeclarationGroup(JavaBlockNode blockNode) {
        boolean containsVariable = false;

        for (ASTNode child : blockNode.getChildren()) {
            if (child instanceof JavaVariableNode) {
                containsVariable = true;
                continue;
            }

            // Annotations may also appear in a declaration group.
            if ("JavaAnnotation".equals(child.getNodeType())) {
                continue;
            }

            return false;
        }

        return containsVariable;
    }





    private void visitLoop(JavaLoopNode loopNode, Scope parentScope) {

        if (parentScope == null) {
            for (ASTNode child : loopNode.getChildren()) {
                visit(child, null);
            }
            return;
        }

        Scope loopScope = new Scope(ScopeKind.LOOP, parentScope);
        scopeByNode.put(loopNode, loopScope);

        if (loopNode.getChildren().isEmpty()) {
            return;
        }

        ASTNode controlNode = loopNode.getChildren().get(0);

        if ("enhanced-for".equals(loopNode.getLoopType())
                && controlNode instanceof JavaVariableNode variable) {

            // Evaluate the iterable expression outside loop-variable scope.
            for (ASTNode initializer : variable.getChildren()) {
                visit(initializer, parentScope);
            }

            // Define the loop variable inside the loop scope.
            defineLocalVariable(variable, loopScope);

        } else {
            // Traditional for control shares the loop scope.
            visitForControl(controlNode, loopScope);
        }

        // The loop body can access the loop variable.
        if (loopNode.getChildren().size() > 1) {
            visit(loopNode.getChildren().get(1), loopScope);
        }
    }

    private void visitForControl(ASTNode controlNode, Scope loopScope) {
        scopeByNode.put(controlNode, loopScope);

        for (ASTNode child : controlNode.getChildren()) {
            visit(child, loopScope);
        }
    }



    private void collectLocalVariable(
            JavaVariableNode variableNode,
            Scope currentScope
    ) {
        if (currentScope == null) {
            return;
        }

        defineLocalVariable(variableNode, currentScope);

        // Visit the initializer after defining the variable.
        for (ASTNode child : variableNode.getChildren()) {
            visit(child, currentScope);
        }
    }

    private void defineLocalVariable(
            JavaVariableNode variableNode,
            Scope currentScope
    ) {
        if (currentScope == null) {
            return;
        }

        Symbol symbol = new Symbol(
                variableNode.getVariableName(),
                SymbolKind.LOCAL_VARIABLE,
                SymbolNamespace.VALUE,
                variableNode.getDataType(),
                null,
                filePath,
                variableNode.getLineNumber()
        );

        if (!currentScope.define(symbol)) {
            context.report(
                    DiagnosticCode.DUPLICATE_VARIABLE,
                    DiagnosticSeverity.ERROR,
                    "Duplicate local variable declaration: "
                            + variableNode.getVariableName(),
                    filePath,
                    variableNode.getLineNumber()
            );
        }

        scopeByNode.put(variableNode, currentScope);
    }
}
