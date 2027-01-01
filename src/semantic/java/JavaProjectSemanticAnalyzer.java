
package semantic.java;

import ast.ASTNode;
import semantic.SemanticAnalysisResult;
import semantic.core.AnalysisContext;
import semantic.symbols.SymbolTable;

import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;

public final class JavaProjectSemanticAnalyzer {

    private SymbolTable symbolTable = new SymbolTable();

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    public SemanticAnalysisResult analyze(
            Map<Path, ASTNode> compilationUnits
    ) {
        Objects.requireNonNull(compilationUnits);

        AnalysisContext context = new AnalysisContext();
        symbolTable = new SymbolTable();

        JavaDeclarationCollector declarationCollector =
                new JavaDeclarationCollector(symbolTable, context);

        // Pass 1: Collect declarations from all Java files.
        for (Map.Entry<Path, ASTNode> entry
                : compilationUnits.entrySet()) {

            declarationCollector.collect(
                    entry.getValue(),
                    entry.getKey().toString()
            );
        }

        // Pass 2: Build scopes and perform semantic checks.
        for (Map.Entry<Path, ASTNode> entry
                : compilationUnits.entrySet()) {

            Path filePath = entry.getKey();
            ASTNode root = entry.getValue();

            JavaScopeBuilder scopeBuilder =
                    new JavaScopeBuilder(declarationCollector, context);

            scopeBuilder.build(root, filePath.toString());

            JavaSemanticAnalyzer analyzer =
                    new JavaSemanticAnalyzer(scopeBuilder, context);

            analyzer.analyze(root, filePath.toString());
        }

        return new SemanticAnalysisResult(
                context.getDiagnosticCollector()
        );
    }
}
