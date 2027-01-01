package semantic.java;

import ast.ASTNode;
import ast.java.JavaClassNode;
import ast.java.JavaConstructorNode;
import ast.java.JavaExpressionNode;
import ast.java.JavaFieldNode;
import ast.java.JavaMethodNode;
import ast.java.JavaParameterNode;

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
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class JavaDeclarationCollector {

    private final SymbolTable symbolTable;
    private final AnalysisContext context;

    private final Map<ASTNode, Scope> scopeByNode =
            new IdentityHashMap<>();

    private String filePath;

    public JavaDeclarationCollector(
            SymbolTable symbolTable,
            AnalysisContext context
    ) {
        this.symbolTable = Objects.requireNonNull(symbolTable);
        this.context = Objects.requireNonNull(context);
    }

    public void collect(ASTNode root, String filePath) {
        Objects.requireNonNull(root);

        this.filePath = filePath;

        collectNode(root, symbolTable.getGlobalScope());
    }

    public Scope getScope(ASTNode node) {
        return scopeByNode.get(node);
    }

    public Map<ASTNode, Scope> getScopeMappings() {
        return Map.copyOf(scopeByNode);
    }

    private void collectNode(ASTNode node, Scope parentScope) {

        if (node instanceof JavaClassNode classNode) {
            collectClass(classNode, parentScope);
            return;
        }

        if (node instanceof JavaFieldNode fieldNode) {
            collectField(fieldNode, parentScope);
            return;
        }

        if (node instanceof JavaMethodNode methodNode) {
            collectMethod(methodNode, parentScope);
            return;
        }

        if (node instanceof JavaConstructorNode constructorNode) {
            collectConstructor(constructorNode, parentScope);
            return;
        }

        if (node instanceof JavaExpressionNode expressionNode
                && "field-declaration".equals(
                expressionNode.getOperator())) {

            for (ASTNode child : expressionNode.getChildren()) {
                collectNode(child, parentScope);
            }

            return;
        }

        for (ASTNode child : node.getChildren()) {
            collectNode(child, parentScope);
        }
    }

    private void collectClass(
            JavaClassNode node,
            Scope parentScope
    ) {
        Symbol classSymbol = new Symbol(
                node.getClassName(),
                SymbolKind.CLASS,
                SymbolNamespace.TYPE,
                null,
                null,
                filePath,
                node.getLineNumber()
        );

        if (!parentScope.define(classSymbol)) {
            report(
                    DiagnosticCode.DUPLICATE_CLASS,
                    "Duplicate class declaration: "
                            + node.getClassName(),
                    node.getLineNumber()
            );
        }

        Scope classScope = new Scope(
                ScopeKind.CLASS,
                parentScope,
                node.getClassName()
        );

        scopeByNode.put(node, classScope);

        for (ASTNode child : node.getChildren()) {
            collectNode(child, classScope);
        }
    }

    private void collectField(
            JavaFieldNode node,
            Scope classScope
    ) {
        Symbol fieldSymbol = new Symbol(
                node.getFieldName(),
                SymbolKind.FIELD,
                SymbolNamespace.VALUE,
                node.getDataType(),
                null,
                filePath,
                node.getLineNumber()
        );

        if (!classScope.define(fieldSymbol)) {
            report(
                    DiagnosticCode.DUPLICATE_FIELD,
                    "Duplicate field declaration: "
                            + node.getFieldName(),
                    node.getLineNumber()
            );
        }
    }

    private void collectMethod(
            JavaMethodNode node,
            Scope classScope
    ) {
        List<JavaParameterNode> parameters =
                getParameters(node);

        String signature = buildSignature(parameters);

        Symbol methodSymbol = new Symbol(
                node.getMethodName(),
                SymbolKind.METHOD,
                SymbolNamespace.METHOD,
                node.getReturnType(),
                signature,
                filePath,
                node.getLineNumber()
        );

        if (!classScope.define(methodSymbol)) {
            report(
                    DiagnosticCode.DUPLICATE_METHOD,
                    "Duplicate method declaration: "
                            + node.getMethodName() + signature,
                    node.getLineNumber()
            );
        }

        Scope methodScope = new Scope(
                ScopeKind.METHOD,
                classScope,
                node.getMethodName() + signature
        );

        scopeByNode.put(node, methodScope);

        collectParameters(parameters, methodScope);

        collectMethodBody(node, methodScope);
    }

    private void collectConstructor(
            JavaConstructorNode node,
            Scope classScope
    ) {
        List<JavaParameterNode> parameters =
                getParameters(node);

        String signature = buildSignature(parameters);

        Symbol constructorSymbol = new Symbol(
                node.getConstructorName(),
                SymbolKind.CONSTRUCTOR,
                SymbolNamespace.CONSTRUCTOR,
                null,
                signature,
                filePath,
                node.getLineNumber()
        );

        if (!classScope.define(constructorSymbol)) {
            report(
                    DiagnosticCode.DUPLICATE_CONSTRUCTOR,
                    "Duplicate constructor declaration: "
                            + node.getConstructorName() + signature,
                    node.getLineNumber()
            );
        }

        Scope constructorScope = new Scope(
                ScopeKind.CONSTRUCTOR,
                classScope,
                node.getConstructorName() + signature
        );

        scopeByNode.put(node, constructorScope);

        collectParameters(parameters, constructorScope);

        collectMethodBody(node, constructorScope);
    }

    private List<JavaParameterNode> getParameters(ASTNode node) {
        return node.getChildren().stream()
                .filter(JavaParameterNode.class::isInstance)
                .map(JavaParameterNode.class::cast)
                .toList();
    }

    private String buildSignature(
            List<JavaParameterNode> parameters
    ) {
        StringBuilder signature = new StringBuilder("(");

        for (int i = 0; i < parameters.size(); i++) {
            if (i > 0) {
                signature.append(",");
            }

            signature.append(
                    normalizeType(parameters.get(i).getDataType())
            );
        }

        return signature.append(")").toString();
    }

    private String normalizeType(String type) {
        return type == null ? "?" : type.replaceAll("\\s+", "");
    }

    private void collectParameters(
            List<JavaParameterNode> parameters,
            Scope methodScope
    ) {
        for (JavaParameterNode parameter : parameters) {

            Symbol parameterSymbol = new Symbol(
                    parameter.getParameterName(),
                    SymbolKind.PARAMETER,
                    SymbolNamespace.VALUE,
                    parameter.getDataType(),
                    null,
                    filePath,
                    parameter.getLineNumber()
            );

            if (!methodScope.define(parameterSymbol)) {
                report(
                        DiagnosticCode.DUPLICATE_VARIABLE,
                        "Duplicate parameter declaration: "
                                + parameter.getParameterName(),
                        parameter.getLineNumber()
                );
            }
        }
    }

    private void collectMethodBody(
            ASTNode methodNode,
            Scope methodScope
    ) {
        for (ASTNode child : methodNode.getChildren()) {

            if (child instanceof JavaParameterNode) {
                continue;
            }

            collectNode(child, methodScope);
        }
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
}